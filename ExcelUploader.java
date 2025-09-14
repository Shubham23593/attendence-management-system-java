import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUploader extends JFrame {

    private JTextField yearField, divisionField;
    private JButton uploadButton;

    public ExcelUploader() {
        setTitle("Excel Upload - Attendance Management");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel yearLabel = new JLabel("Year:");
        yearLabel.setBounds(50, 30, 100, 25);
        add(yearLabel);

        yearField = new JTextField();
        yearField.setBounds(150, 30, 180, 25);
        add(yearField);

        JLabel divisionLabel = new JLabel("Division:");
        divisionLabel.setBounds(50, 70, 100, 25);
        add(divisionLabel);

        divisionField = new JTextField();
        divisionField.setBounds(150, 70, 180, 25);
        add(divisionField);

        uploadButton = new JButton("Upload Excel");
        uploadButton.setBounds(120, 130, 150, 40);
        add(uploadButton);

        uploadButton.addActionListener(e -> uploadExcel());

        setVisible(true);
    }

    private void uploadExcel() {
        String year = yearField.getText().trim();
        String division = divisionField.getText().trim();

        if (year.isEmpty() || division.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Year and Division.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String tableName = year + "_" + division;

        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File excelFile = fileChooser.getSelectedFile();

        try (FileInputStream fis = new FileInputStream(excelFile);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12");

            // Make sure table exists or create
            String createTable = "CREATE TABLE IF NOT EXISTS `" + tableName + "` (" +
                    "name VARCHAR(50), " +
                    "roll INT, " +
                    "email VARCHAR(50), " +
                    "phone BIGINT PRIMARY KEY, " +
                    "gender CHAR(50), " +
                    "class CHAR(50))";
            Statement stmt = con.createStatement();
            stmt.execute(createTable);

            String insertSQL = "INSERT INTO `" + tableName + "` (name, roll, email, phone, gender, class) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);

            int insertedCount = 0;
            for (int i = 1; i <= sheet.getLastRowNum(); i++) { // Start from row 1 (row 0 = header)
                Row row = sheet.getRow(i);
                if (row == null) continue;

                String name = getCellValue(row.getCell(0));
                int roll = (int) row.getCell(1).getNumericCellValue();
                String email = getCellValue(row.getCell(2));
                long phone = (long) row.getCell(3).getNumericCellValue();
                String gender = getCellValue(row.getCell(4));
                String cls = getCellValue(row.getCell(5));

                ps.setString(1, name);
                ps.setInt(2, roll);
                ps.setString(3, email);
                ps.setLong(4, phone);
                ps.setString(5, gender);
                ps.setString(6, cls);

                try {
                    ps.executeUpdate();
                    insertedCount++;
                } catch (SQLIntegrityConstraintViolationException dup) {
                    // Skip duplicate primary key (phone)
                }
            }

            JOptionPane.showMessageDialog(this, insertedCount + " records uploaded successfully to table: " + tableName, "Success", JOptionPane.INFORMATION_MESSAGE);
            ps.close();
            con.close();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Upload Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        if (cell.getCellType() == CellType.STRING) return cell.getStringCellValue();
        if (cell.getCellType() == CellType.NUMERIC) return String.valueOf((long) cell.getNumericCellValue());
        return "";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ExcelUploader::new);
    }
}

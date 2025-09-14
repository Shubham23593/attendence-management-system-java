////import javax.swing.*;
////import javax.swing.table.DefaultTableCellRenderer;
////import javax.swing.table.DefaultTableModel;
////import java.awt.*;
////import java.awt.datatransfer.StringSelection;
////import java.sql.*;
////import java.util.ArrayList;
////
////class AbsentStudentReport extends JFrame {
////    AbsentStudentReport(String subject, String date, String time, String username1, Object[][] absentStudents, String username) {
////        setTitle("Daily Attendance Report");
////        setSize(800, 600);
////        setLayout(null);
////        getContentPane().setBackground(new Color(230, 240, 250));
////        setLocationRelativeTo(null);
////        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
////
////        Font titleFont = new Font("Arial", Font.BOLD, 24);
////        Font labelFont = new Font("Arial", Font.PLAIN, 18);
////
////        JLabel title = new JLabel("Daily Attendance Report", JLabel.CENTER);
////        title.setFont(titleFont);
////        title.setBounds(200, 20, 400, 30);
////        add(title);
////
////        JLabel subjectLabel = new JLabel("Subject: " + subject);
////        JLabel dateLabel = new JLabel("Date: " + date);
////        JLabel timeLabel = new JLabel("Time: " + time);
////        JLabel teacherLabel = new JLabel("Subject Teacher: " + username1);
////
////        subjectLabel.setBounds(50, 70, 300, 30);
////        dateLabel.setBounds(50, 110, 300, 30);
////        timeLabel.setBounds(50, 150, 300, 30);
////        teacherLabel.setBounds(50, 190, 300, 30);
////
////        subjectLabel.setFont(labelFont);
////        dateLabel.setFont(labelFont);
////        timeLabel.setFont(labelFont);
////        teacherLabel.setFont(labelFont);
////
////        add(subjectLabel);
////        add(dateLabel);
////        add(timeLabel);
////        add(teacherLabel);
////
////        JButton copyButton = new JButton("Copy");
////        copyButton.setBounds(600, 70, 100, 30);
////        add(copyButton);
////
////        JButton backButton = new JButton("Back");
////        backButton.setBounds(600, 110, 100, 30);
////        add(backButton);
////
////        String[] columnNames = {"Roll No", "Name"};
////        DefaultTableModel model = new DefaultTableModel(absentStudents, columnNames);
////        JTable table = new JTable(model);
////        table.setFont(new Font("Arial", Font.PLAIN, 16));
////        table.setRowHeight(25);
////
////        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
////        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
////        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
////        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
////
////        JScrollPane scrollPane = new JScrollPane(table);
////        scrollPane.setBounds(50, 240, 700, 300);
////        add(scrollPane);
////
////        copyButton.addActionListener(e -> {
////            StringBuilder data = new StringBuilder();
////            data.append("Subject: ").append(subject).append("\n")
////                    .append("Date: ").append(date).append("\n")
////                    .append("Time: ").append(time).append("\n")
////                    .append("Subject Teacher: ").append(username1).append("\n\n")
////                    .append("Absent Students:\n");
////            for (Object[] row : absentStudents) {
////                if (row[0] != null && row[1] != null) {
////                    data.append("Roll No: ").append(row[0])
////                            .append(" - Name: ").append(row[1]).append("\n");
////                }
////            }
////            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(data.toString()), null);
////            JOptionPane.showMessageDialog(this, "Copied to clipboard!");
////        });
////
////        backButton.addActionListener(
////                a->{
//////                    new Table3(username);
////                    dispose();
////                }
////        );
////
////
////        setVisible(true);
////    }
////}
////
////
////class Table1 extends JFrame {
////    Table1(String username1, String username) {
////        setTitle("Attendance Sheet");
////        setSize(1200, 700);
////        setLayout(null);
////        getContentPane().setBackground(new Color(245, 250, 240));
////        setLocationRelativeTo(null);
////        setDefaultCloseOperation(EXIT_ON_CLOSE);
////
////        Font titleFont = new Font("Arial", Font.BOLD, 24);
////
////        JLabel title = new JLabel("Attendance Sheet FE Div A", JLabel.CENTER);
////        title.setFont(titleFont);
////        title.setBounds(450, 20, 350, 30);
////        add(title);
////
////        JLabel rollLabel = new JLabel("Absent Roll Nos:");
////        JLabel subjectLabel = new JLabel("Subject:");
////        JLabel dateLabel = new JLabel("Date:");
////        JLabel timeLabel = new JLabel("Time:");
////
////        JTextField rollInput = new JTextField();
////        JTextField subjectInput = new JTextField();
////        JTextField dateInput = new JTextField();
////
////        String[] hours = new String[12];
////        String[] minutes = new String[60];
////        for (int i = 0; i < 12; i++) hours[i] = String.format("%02d", i + 1);
////        for (int i = 0; i < 60; i++) minutes[i] = String.format("%02d", i);
////
////        JComboBox<String> startHour = new JComboBox<>(hours);
////        JComboBox<String> startMin = new JComboBox<>(minutes);
////        JComboBox<String> startAmPm = new JComboBox<>(new String[]{"AM", "PM"});
////
////        JComboBox<String> endHour = new JComboBox<>(hours);
////        JComboBox<String> endMin = new JComboBox<>(minutes);
////        JComboBox<String> endAmPm = new JComboBox<>(new String[]{"AM", "PM"});
////
////        JButton searchButton = new JButton("Search");
////        JButton backButton = new JButton("Back");
////
////
////
////        rollLabel.setBounds(50, 80, 120, 30);
////        rollInput.setBounds(180, 80, 200, 30);
////        subjectLabel.setBounds(400, 80, 80, 30);
////        subjectInput.setBounds(480, 80, 150, 30);
////        dateLabel.setBounds(650, 80, 50, 30);
////        dateInput.setBounds(700,80, 100, 30);
////
////
////        timeLabel.setBounds(50, 130, 50, 30);
////        startHour.setBounds(110, 130, 60, 30);
////        startMin.setBounds(180, 130, 60, 30);
////        startAmPm.setBounds(250,130, 70, 30);
////        endHour.setBounds(340,130, 60, 30);
////        endMin.setBounds(410, 130, 60, 30);
////        endAmPm.setBounds(480, 130, 70, 30);
////        searchButton.setBounds(580, 130, 100, 30);
////        backButton.setBounds(700, 130, 100, 30);
////
////
////        add(rollLabel);
////        add(rollInput);
////        add(subjectLabel);
////        add(subjectInput);
////        add(dateLabel);
////        add(dateInput);
////        add(timeLabel);
////        add(startHour);
////        add(startMin);
////        add(startAmPm);
////        add(endHour);
////        add(endMin);
////        add(endAmPm);
////        add(searchButton);
////        add(backButton);
////
////        String[] cols = {"Roll No", "Name"};
////        DefaultTableModel model = new DefaultTableModel(cols, 0);
////        JTable table = new JTable(model);
////        table.setRowHeight(25);
////
////        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
////        center.setHorizontalAlignment(JLabel.CENTER);
////        table.getColumnModel().getColumn(0).setCellRenderer(center);
////        table.getColumnModel().getColumn(1).setCellRenderer(center);
////
////        JScrollPane scrollPane = new JScrollPane(table);
////        scrollPane.setBounds(50, 180, 1100, 400);
////        add(scrollPane);
////
////        searchButton.addActionListener(e -> {
////            model.setRowCount(0);
////            String absentRolls = rollInput.getText();
////            String subject = subjectInput.getText();
////            String date = dateInput.getText();
////            String time = startHour.getSelectedItem() + ":" + startMin.getSelectedItem() + " " + startAmPm.getSelectedItem()
////                    + " to " + endHour.getSelectedItem() + ":" + endMin.getSelectedItem() + " " + endAmPm.getSelectedItem();
////
////            String[] rollNumbers = absentRolls.split("[, ]+");
////            ArrayList<Object[]> absentList = new ArrayList<>();
////
////            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "Omk@r9090")) {
////                String sql = "SELECT roll, name FROM fea WHERE roll = ?";
////                try (PreparedStatement pst = con.prepareStatement(sql)) {
////                    for (String roll : rollNumbers) {
////                        if (!roll.trim().isEmpty()) {
////                            pst.setString(1, roll.trim());
////                            ResultSet rs = pst.executeQuery();
////                            while (rs.next()) {
////                                Object[] row = {rs.getString("roll"), rs.getString("name")};
////                                absentList.add(row);
////                                model.addRow(row);
////                            }
////                        }
////                    }
////                    Object[][] absentStudents = absentList.toArray(new Object[0][0]);
////                    new AbsentStudentReport(subject, date, time, username1, absentStudents,username);
////                }
////            } catch (Exception ex) {
////                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
////            }
////        });
////
////        backButton.addActionListener(a -> new Div(username));
////
////        setVisible(true);
////    }
////}
////
////
////public class Attendance {
////    public static void main(String[] args) {
////        String username1 = JOptionPane.showInputDialog("Enter your name:");
////        new Table1(username1,"");
////    }
////}
//
//import javax.swing.*;
//import javax.swing.table.DefaultTableCellRenderer;
//import javax.swing.table.DefaultTableModel;
//import java.awt.*;
//import java.awt.datatransfer.StringSelection;
//import java.awt.event.*;
//import java.sql.*;
//import java.text.SimpleDateFormat;
//import java.util.List;
//import java.util.ArrayList;
//import java.util.Collections;
//import com.toedter.calendar.JDateChooser;
//
//class AbsentStudentReport extends JFrame {
//    AbsentStudentReport(String subject, String date, String time, String username1, Object[][] absentStudents, String username) {
//        setTitle("Daily Attendance Report");
//        setExtendedState(JFrame.MAXIMIZED_BOTH); // Keep this maximized for reports
//        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
//        setMinimumSize(new Dimension(1000, 700));
//        getContentPane().setBackground(new Color(227, 242, 253));
//
//        // Use GridBagLayout for flexible, responsive design
//        getContentPane().setLayout(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.insets = new Insets(5, 10, 5, 10);
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//
//        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
//        Font labelFont = new Font("Segoe UI", Font.PLAIN, 18);
//        Font collegeFont = new Font("Segoe UI", Font.BOLD, 20);
//        Color buttonColor = new Color(25, 118, 210);
//        Color textColor = new Color(13, 71, 161);
//
//        // --- Header Panel ---
//        JPanel headerPanel = new JPanel(new GridBagLayout());
//        headerPanel.setOpaque(false);
//        GridBagConstraints gbcHeader = new GridBagConstraints();
//        gbcHeader.insets = new Insets(5, 5, 5, 5);
//        gbcHeader.fill = GridBagConstraints.HORIZONTAL;
//
//        JLabel collegeNameLabel = new JLabel("Watumull College Of Engineering And Technology", JLabel.CENTER);
//        collegeNameLabel.setFont(collegeFont);
//        collegeNameLabel.setForeground(textColor);
//        gbcHeader.gridx = 0;
//        gbcHeader.gridy = 0;
//        gbcHeader.gridwidth = 2;
//        gbcHeader.weightx = 1.0;
//        headerPanel.add(collegeNameLabel, gbcHeader);
//
//        JLabel title = new JLabel("Daily Attendance Report", JLabel.CENTER);
//        title.setFont(titleFont);
//        title.setForeground(textColor);
//        gbcHeader.gridy = 1;
//        headerPanel.add(title, gbcHeader);
//
//        gbc.gridx = 0;
//        gbc.gridy = 0;
//        gbc.gridwidth = 2;
//        gbc.weightx = 1.0;
//        getContentPane().add(headerPanel, gbc);
//
//        // --- Info and Buttons Panel ---
//        JPanel infoPanel = new JPanel(new GridBagLayout());
//        infoPanel.setOpaque(false);
//        GridBagConstraints gbcInfo = new GridBagConstraints();
//        gbcInfo.insets = new Insets(5, 10, 5, 10);
//        gbcInfo.anchor = GridBagConstraints.WEST;
//        gbcInfo.fill = GridBagConstraints.HORIZONTAL;
//
//        JLabel subjectLabel = new JLabel("Subject: " + subject);
//        JLabel dateLabel = new JLabel("Date: " + date);
//        JLabel timeLabel = new JLabel("Time: " + time);
//        JLabel teacherLabel = new JLabel("Subject Teacher: " + username1);
//
//        subjectLabel.setFont(labelFont);
//        dateLabel.setFont(labelFont);
//        timeLabel.setFont(labelFont);
//        teacherLabel.setFont(labelFont);
//
//        gbcInfo.gridx = 0;
//        gbcInfo.gridy = 0;
//        infoPanel.add(subjectLabel, gbcInfo);
//        gbcInfo.gridy = 1;
//        infoPanel.add(dateLabel, gbcInfo);
//        gbcInfo.gridy = 2;
//        infoPanel.add(timeLabel, gbcInfo);
//        gbcInfo.gridy = 3;
//        infoPanel.add(teacherLabel, gbcInfo);
//
//        JButton copyButton = new JButton("Copy");
//        copyButton.setBackground(buttonColor);
//        copyButton.setForeground(Color.WHITE);
//        JButton wsp = new JButton("WhatsApp");
//        wsp.setBackground(buttonColor);
//        wsp.setForeground(Color.WHITE);
//        JButton backButton = new JButton("Back");
//        backButton.setBackground(buttonColor);
//        backButton.setForeground(Color.WHITE);
//
//        gbcInfo.gridx = 1;
//        gbcInfo.gridy = 0;
//        gbcInfo.anchor = GridBagConstraints.EAST;
//        gbcInfo.fill = GridBagConstraints.NONE;
//        gbcInfo.insets = new Insets(5, 50, 5, 10);
//        infoPanel.add(copyButton, gbcInfo);
//        gbcInfo.gridy = 1;
//        infoPanel.add(wsp, gbcInfo);
//        gbcInfo.gridy = 2;
//        infoPanel.add(backButton, gbcInfo);
//
//        gbc.gridx = 0;
//        gbc.gridy = 1;
//        gbc.gridwidth = 2;
//        getContentPane().add(infoPanel, gbc);
//
//        // --- Table Panel ---
//        String[] columnNames = {"Roll No", "Name"};
//        DefaultTableModel tableModel = new DefaultTableModel(absentStudents, columnNames);
//        JTable table = new JTable(tableModel);
//        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
//        table.setRowHeight(25);
//        table.setBackground(Color.WHITE);
//
//        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
//        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
//        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
//        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
//
//        JScrollPane scrollPane = new JScrollPane(table);
//        gbc.gridy = 2;
//        gbc.weighty = 1.0;
//        gbc.fill = GridBagConstraints.BOTH;
//        getContentPane().add(scrollPane, gbc);
//
//        // Action Listeners
//        copyButton.addActionListener(e -> {
//            StringBuilder data = new StringBuilder();
//            data.append("Watumull College Of Engineering And Technology\n")
//                    .append("Daily Attendance Report\n\n")
//                    .append("Subject: ").append(subject).append("\n")
//                    .append("Date: ").append(date).append("\n")
//                    .append("Time: ").append(time).append("\n")
//                    .append("Subject Teacher: ").append(username1).append("\n\n")
//                    .append("Absent Students:\n");
//            for (Object[] row : absentStudents) {
//                if (row[0] != null && row[1] != null) {
//                    data.append("Roll No: ").append(row[0]).append(" - Name: ").append(row[1]).append("\n");
//                }
//            }
//            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(data.toString()), null);
//            JOptionPane.showMessageDialog(this, "Copied to clipboard!");
//        });
//
//        wsp.addActionListener(e -> {
//            StringBuilder data = new StringBuilder();
//            data.append("Watumull College Of Engineering And Technology\n")
//                    .append("Daily Attendance Report\n\n")
//                    .append("Subject: ").append(subject).append("\n")
//                    .append("Date: ").append(date).append("\n")
//                    .append("Time: ").append(time).append("\n")
//                    .append("Subject Teacher: ").append(username1).append("\n\n")
//                    .append("Absent Students:\n");
//
//            for (int i = 0; i < tableModel.getRowCount(); i++) {
//                data.append("Roll No: ")
//                        .append(tableModel.getValueAt(i, 0)).append(" - Name: ")
//                        .append(tableModel.getValueAt(i, 1)).append("\n");
//            }
//
//            try {
//                String message = java.net.URLEncoder.encode(data.toString(), "UTF-8");
//                String url = "https://wa.me/?text=" + message;
//                Desktop.getDesktop().browse(new java.net.URI(url));
//            } catch (Exception ex) {
//                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
//            }
//        });
//
//        backButton.addActionListener(a -> dispose());
//
//        setVisible(true);
//    }
//}
//
//
//class Table1 extends JFrame {
//    Table1(String username1, String username) {
//        setTitle("Attendance Sheet");
//        setSize(1200, 850); // Set a fixed size
//        setLocationRelativeTo(null); // Center the frame
//        setResizable(true); // Make frame non-resizable
//        setDefaultCloseOperation(EXIT_ON_CLOSE);
//        getContentPane().setBackground(new Color(227, 242, 253));
//
//        // Main container for the frame
//        getContentPane().setLayout(new GridBagLayout());
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.insets = new Insets(10, 10, 10, 10);
//
//        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
//        Font labelFont = new Font("Segoe UI", Font.PLAIN, 18);
//        Color buttonColor = new Color(25, 118, 210);
//        Color textColor = new Color(13, 71, 161);
//
//        // --- Form Panel (holds all input fields and buttons) ---
//        JPanel formPanel = new JPanel(new GridBagLayout());
//        formPanel.setOpaque(false);
//
//        GridBagConstraints gbcForm = new GridBagConstraints();
//        gbcForm.insets = new Insets(10, 5, 10, 5);
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//
//        // Title
//        JLabel title = new JLabel("Attendance Sheet FE Div A", JLabel.CENTER);
//        title.setFont(titleFont);
//        title.setForeground(textColor);
//        gbcForm.gridx = 0;
//        gbcForm.gridy = 0;
//        gbcForm.gridwidth = 6;
//        gbcForm.weightx = 1.0;
//        gbcForm.anchor = GridBagConstraints.CENTER;
//        formPanel.add(title, gbcForm);
//
//        // --- Row 1: Absent Roll Nos, Subject, Date ---
//        gbcForm.gridwidth = 1;
//        gbcForm.weightx = 0;
//        gbcForm.fill = GridBagConstraints.NONE;
//        gbcForm.anchor = GridBagConstraints.WEST;
//
//        JLabel rollLabel = new JLabel("Absent Roll Nos:");
//        rollLabel.setFont(labelFont);
//        gbcForm.gridx = 0;
//        gbcForm.gridy = 1;
//        formPanel.add(rollLabel, gbcForm);
//
//        JTextField rollInput = new JTextField(10);
//        gbcForm.gridx = 1;
//        gbcForm.weightx = 0.5;
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//        formPanel.add(rollInput, gbcForm);
//
//        JLabel subjectLabel = new JLabel("Subject:");
//        subjectLabel.setFont(labelFont);
//        gbcForm.gridx = 2;
//        gbcForm.weightx = 0;
//        gbcForm.fill = GridBagConstraints.NONE;
//        formPanel.add(subjectLabel, gbcForm);
//
//        JTextField subjectInput = new JTextField(10);
//        gbcForm.gridx = 3;
//        gbcForm.weightx = 0.5;
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//        formPanel.add(subjectInput, gbcForm);
//
//        JLabel dateLabel = new JLabel("Date:");
//        dateLabel.setFont(labelFont);
//        gbcForm.gridx = 4;
//        gbcForm.weightx = 0;
//        gbcForm.fill = GridBagConstraints.NONE;
//        formPanel.add(dateLabel, gbcForm);
//
//        JDateChooser dateInput = new JDateChooser();
//        dateInput.setDateFormatString("dd-MM-yyyy");
//        dateInput.setPreferredSize(new Dimension(150, 30));
//        gbcForm.gridx = 5;
//        gbcForm.weightx = 0.5;
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//        formPanel.add(dateInput, gbcForm);
//
//        // --- Row 2: Time ---
//        JLabel timeLabel = new JLabel("Time:");
//        timeLabel.setFont(labelFont);
//        gbcForm.gridx = 0;
//        gbcForm.gridy = 2;
//        gbcForm.weightx = 0;
//        gbcForm.fill = GridBagConstraints.NONE;
//        formPanel.add(timeLabel, gbcForm);
//
//        // Nested panel for time pickers to group them
//        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
//        timePanel.setOpaque(false);
//
//        String[] hours = new String[12];
//        String[] minutes = new String[60];
//        for (int i = 0; i < 12; i++) hours[i] = String.format("%02d", i + 1);
//        for (int i = 0; i < 60; i++) minutes[i] = String.format("%02d", i);
//
//        JComboBox<String> startHour = new JComboBox<>(hours);
//        JComboBox<String> startMin = new JComboBox<>(minutes);
//        JComboBox<String> startAmPm = new JComboBox<>(new String[]{"AM", "PM"});
//        JComboBox<String> endHour = new JComboBox<>(hours);
//        JComboBox<String> endMin = new JComboBox<>(minutes);
//        JComboBox<String> endAmPm = new JComboBox<>(new String[]{"AM", "PM"});
//
//        Dimension timeComboSize = new Dimension(60, 30);
//        startHour.setPreferredSize(timeComboSize);
//        startMin.setPreferredSize(timeComboSize);
//        startAmPm.setPreferredSize(timeComboSize);
//        endHour.setPreferredSize(timeComboSize);
//        endMin.setPreferredSize(timeComboSize);
//        endAmPm.setPreferredSize(timeComboSize);
//
//        timePanel.add(startHour);
//        timePanel.add(startMin);
//        timePanel.add(startAmPm);
//        timePanel.add(new JLabel("to"));
//        timePanel.add(endHour);
//        timePanel.add(endMin);
//        timePanel.add(endAmPm);
//
//        gbcForm.gridx = 1;
//        gbcForm.gridy = 2;
//        gbcForm.gridwidth = 5;
//        gbcForm.weightx = 1.0;
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//        formPanel.add(timePanel, gbcForm);
//
//        // --- Row 3: Buttons ---
//        gbcForm.insets = new Insets(20, 5, 10, 5);
//        JButton searchButton = new JButton("Search");
//        searchButton.setBackground(buttonColor);
//        searchButton.setForeground(Color.WHITE);
//        searchButton.setPreferredSize(new Dimension(200, 40));
//
//        JButton backButton = new JButton("Back");
//        backButton.setBackground(buttonColor);
//        backButton.setForeground(Color.WHITE);
//        backButton.setPreferredSize(new Dimension(200, 40));
//
//        gbcForm.gridx = 0;
//        gbcForm.gridy = 3;
//        gbcForm.gridwidth = 3;
//        gbcForm.weightx = 1.0;
//        gbcForm.fill = GridBagConstraints.HORIZONTAL;
//        gbcForm.anchor = GridBagConstraints.CENTER;
//        formPanel.add(searchButton, gbcForm);
//
//        gbcForm.gridx = 3;
//        gbcForm.gridy = 3;
//        gbcForm.gridwidth = 3;
//        formPanel.add(backButton, gbcForm);
//
//        // Add formPanel to the main content pane
//        gbc.gridx = 0;
//        gbc.gridy = 0;
//        gbc.weightx = 1.0;
//        gbc.fill = GridBagConstraints.HORIZONTAL;
//        gbc.anchor = GridBagConstraints.NORTH;
//        getContentPane().add(formPanel, gbc);
//
//        // --- Table Panel ---
//        String[] cols = {"Roll No", "Name"};
//        DefaultTableModel model = new DefaultTableModel(cols, 0);
//        JTable table = new JTable(model);
//        table.setRowHeight(25);
//        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
//        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
//        center.setHorizontalAlignment(JLabel.CENTER);
//        table.getColumnModel().getColumn(0).setCellRenderer(center);
//        table.getColumnModel().getColumn(1).setCellRenderer(center);
//
//        JScrollPane scrollPane = new JScrollPane(table);
//        gbc.gridy = 1;
//        gbc.weighty = 1.0;
//        gbc.fill = GridBagConstraints.BOTH;
//        gbc.insets = new Insets(10, 50, 50, 50);
//        getContentPane().add(scrollPane, gbc);
//
//        // Action Listeners (NO LOGIC CHANGES)
//        searchButton.addActionListener(e -> {
//            model.setRowCount(0);
//
//            String absentRolls = rollInput.getText();
//            String subject = subjectInput.getText();
//
//            java.util.Date selectedDate = dateInput.getDate();
//            if (selectedDate == null) {
//                JOptionPane.showMessageDialog(null, "Please select a date.");
//                return;
//            }
//            String date = new SimpleDateFormat("dd-MM-yyyy").format(selectedDate);
//
//            String time = startHour.getSelectedItem() + ":" + startMin.getSelectedItem() + " " + startAmPm.getSelectedItem()
//                    + " to " + endHour.getSelectedItem() + ":" + endMin.getSelectedItem() + " " + endAmPm.getSelectedItem();
//
//            String[] rawRolls = absentRolls.split("[, ]+");
//            List<Integer> rollNumbers = new ArrayList<>();
//            for (String roll : rawRolls) {
//                if (!roll.trim().isEmpty()) {
//                    try {
//                        rollNumbers.add(Integer.parseInt(roll.trim()));
//                    } catch (NumberFormatException nfe) {
//                        JOptionPane.showMessageDialog(null, "Invalid roll number: " + roll);
//                        return;
//                    }
//                }
//            }
//
//            if (rollNumbers.isEmpty()) {
//                JOptionPane.showMessageDialog(null, "Please enter at least one roll number.");
//                return;
//            }
//
//            ArrayList<Object[]> absentList = new ArrayList<>();
//
//            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12")) {
//                String placeholders = String.join(",", Collections.nCopies(rollNumbers.size(), "?"));
//                String sql = "SELECT roll, name FROM fea WHERE roll IN (" + placeholders + ") ORDER BY roll ASC";
//
//                try (PreparedStatement pst = con.prepareStatement(sql)) {
//                    for (int i = 0; i < rollNumbers.size(); i++) {
//                        pst.setInt(i + 1, rollNumbers.get(i));
//                    }
//
//                    ResultSet rs = pst.executeQuery();
//                    while (rs.next()) {
//                        Object[] row = {rs.getInt("roll"), rs.getString("name")};
//                        absentList.add(row);
//                        model.addRow(row);
//                    }
//
//                    Object[][] absentStudents = absentList.toArray(new Object[0][0]);
//                    new AbsentStudentReport(subject, date, time, username1, absentStudents, username);
//                }
//            } catch (Exception ex) {
//                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
//            }
//        });
//
//        backButton.addActionListener(a -> new Div(username));
//
//        setVisible(true);
//    }
//}
//
//public class Attendance {
//    public static void main(String[] args) {
//        String username1 = JOptionPane.showInputDialog("Enter your name:");
//        new Table1(username1, "");
//    }
//}

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import com.toedter.calendar.JDateChooser;

class AbsentStudentReport extends JFrame {
    AbsentStudentReport(String subject, String date, String time, String username1, Object[][] absentStudents, String username) {
        setTitle("Daily Attendance Report");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);
        getContentPane().setBackground(new Color(227, 242, 253));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 700));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 18);
        Font collegeFont = new Font("Segoe UI", Font.BOLD, 30);
        Color buttonColor = new Color(25, 118, 210);
        Color textColor = new Color(13, 71, 161);

        JLabel collegeNameLabel = new JLabel("Watumull College Of Engineering And Technology", JLabel.CENTER);
        collegeNameLabel.setFont(collegeFont);
        collegeNameLabel.setForeground(textColor);
        add(collegeNameLabel);

        JLabel title = new JLabel("Daily Attendance Report", JLabel.CENTER);
        title.setFont(titleFont);
        title.setForeground(textColor);
        add(title);

        JLabel subjectLabel = new JLabel("Subject: " + subject);
        JLabel dateLabel = new JLabel("Date: " + date);
        JLabel timeLabel = new JLabel("Time: " + time);
        JLabel teacherLabel = new JLabel("Subject Teacher: " + username1);

        subjectLabel.setFont(labelFont);
        dateLabel.setFont(labelFont);
        timeLabel.setFont(labelFont);
        teacherLabel.setFont(labelFont);

        add(subjectLabel);
        add(dateLabel);
        add(timeLabel);
        add(teacherLabel);

        JButton copyButton = new JButton("Copy");
        copyButton.setBackground(buttonColor);
        copyButton.setForeground(Color.WHITE);
        add(copyButton);

        JButton wsp = new JButton("WhatsApp");
        wsp.setBackground(buttonColor);
        wsp.setForeground(Color.WHITE);
        add(wsp);

        JButton backButton = new JButton("Back");
        backButton.setBackground(buttonColor);
        backButton.setForeground(Color.WHITE);
        add(backButton);

        String[] columnNames = {"Roll No", "Name"};
        DefaultTableModel tableModel = new DefaultTableModel(absentStudents, columnNames);
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(25);
        table.setBackground(Color.WHITE);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        copyButton.addActionListener(e -> {
            StringBuilder data = new StringBuilder();
            data.append("*Watumull College Of Engineering And Technology*\n")
                    .append("*Daily Attendance Report*\n\n")
                    .append("*Subject:* ").append(subject).append("\n")
                    .append("*Date:* ").append(date).append("\n")
                    .append("*Time:* ").append(time).append("\n")
                    .append("*Subject Teacher:* ").append(username1).append("\n\n")
                    .append("*Absent Students:*\n");
            for (Object[] row : absentStudents) {
                if (row[0] != null && row[1] != null) {
                    data.append("Roll No: ").append(row[0]).append(" - Name: ").append(row[1]).append("\n");
                }
            }
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(data.toString()), null);
            JOptionPane.showMessageDialog(this, "Copied to clipboard!");
        });

        wsp.addActionListener(e -> {
            StringBuilder data = new StringBuilder();
            data.append("*Watumull College Of Engineering And Technology*\n")
                    .append("*Daily Attendance Report*\n\n")
                    .append("*Subject:* ").append(subject).append("\n")
                    .append("*Date:* ").append(date).append("\n")
                    .append("*Time:* ").append(time).append("\n")
                    .append("*Subject Teacher:* ").append(username1).append("\n\n")
                    .append("*Absent Students:*\n");

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                data.append("Roll No: ")
                        .append(tableModel.getValueAt(i, 0)).append(" - Name: ")
                        .append(tableModel.getValueAt(i, 1)).append("\n");
            }

            try {
                String message = java.net.URLEncoder.encode(data.toString(), "UTF-8");
                String url = "https://wa.me/?text=" + message;
                Desktop.getDesktop().browse(new java.net.URI(url));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        backButton.addActionListener(a -> dispose());

        // Initial layout
        SwingUtilities.invokeLater(() -> resizeComponents());

        // Resize listener
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                resizeComponents();
            }
        });

        setVisible(true);
    }

    private void resizeComponents() {
        int w = getWidth();
        int h = getHeight();

        for (Component comp : getContentPane().getComponents()) {
            comp.setVisible(false);
        }

        int centerX = w / 2;
        int baseY = 35;

        Component[] comps = getContentPane().getComponents();
        int i = 0;
        comps[i++].setBounds(centerX - 350, baseY, 800, 80);      // College name
        comps[i++].setBounds(centerX - 250, baseY + 60, 500, 30); // Title

        int labelStartX = centerX - 350;
        comps[i++].setBounds(labelStartX, baseY + 90, 300, 30); // Subject
        comps[i++].setBounds(labelStartX, baseY + 130, 300, 30); // Date
        comps[i++].setBounds(labelStartX, baseY + 170, 300, 30); // Time
        comps[i++].setBounds(labelStartX, baseY + 210, 300, 30); // Teacher

        int buttonX = centerX + 150;
        comps[i++].setBounds(buttonX, baseY + 100, 120, 35); // Copy
        comps[i++].setBounds(buttonX, baseY + 140, 120, 35); // WhatsApp
        comps[i++].setBounds(buttonX, baseY + 180, 120, 35); // Back

        comps[i].setBounds(centerX - 350, baseY + 260, 700, h - (baseY + 320)); // Table scroll

        for (Component comp : getContentPane().getComponents()) {
            comp.setVisible(true);
        }
    }
}

// Note: Table12 and Attendance11 class remains unchanged


class Table1 extends JFrame {
    Table1(String username1, String username) {
        setTitle("Attendance Sheet");
        setMinimumSize(new Dimension(1000, 700));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(227, 242, 253)); // Sky blue theme
        setLayout(null);

        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 18);
        Color buttonColor = new Color(25, 118, 210);
        Color textColor = new Color(13, 71, 161);

        JLabel title = new JLabel("Attendance Sheet FE Div A", JLabel.CENTER);
        title.setFont(titleFont);
        title.setForeground(textColor);
        add(title);

        JLabel rollLabel = new JLabel("Absent Roll Nos:");
        rollLabel.setFont(labelFont);
        add(rollLabel);

        JTextField rollInput = new JTextField();
        add(rollInput);

        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setFont(labelFont);
        add(subjectLabel);

        JTextField subjectInput = new JTextField();
        add(subjectInput);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(labelFont);
        add(dateLabel);

        JDateChooser dateInput = new JDateChooser();
        dateInput.setDateFormatString("dd-MM-yyyy");
        add(dateInput);

        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setFont(labelFont);
        add(timeLabel);

        String[] hours = new String[12];
        String[] minutes = new String[60];
        for (int i = 0; i < 12; i++) hours[i] = String.format("%02d", i + 1);
        for (int i = 0; i < 60; i++) minutes[i] = String.format("%02d", i);

        JComboBox<String> startHour = new JComboBox<>(hours);
        JComboBox<String> startMin = new JComboBox<>(minutes);
        JComboBox<String> startAmPm = new JComboBox<>(new String[]{"AM", "PM"});
        JComboBox<String> endHour = new JComboBox<>(hours);
        JComboBox<String> endMin = new JComboBox<>(minutes);
        JComboBox<String> endAmPm = new JComboBox<>(new String[]{"AM", "PM"});

        add(startHour);
        add(startMin);
        add(startAmPm);
        add(endHour);
        add(endMin);
        add(endAmPm);

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(buttonColor);
        searchButton.setForeground(Color.WHITE);
        add(searchButton);

        JButton backButton = new JButton("Back");
        backButton.setBackground(buttonColor);
        backButton.setForeground(Color.WHITE);
        add(backButton);

        String[] cols = {"Roll No", "Name"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        table.setRowHeight(25);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(1).setCellRenderer(center);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        // Resize logic
        SwingUtilities.invokeLater(this::resizeComponents);
        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                resizeComponents();
            }
        });

        searchButton.addActionListener(e -> {
            model.setRowCount(0);

            String absentRolls = rollInput.getText();
            String subject = subjectInput.getText();

            java.util.Date selectedDate = dateInput.getDate();
            if (selectedDate == null) {
                JOptionPane.showMessageDialog(null, "Please select a date.");
                return;
            }
            String date = new java.text.SimpleDateFormat("dd-MM-yyyy").format(selectedDate);

            String time = startHour.getSelectedItem() + ":" + startMin.getSelectedItem() + " " + startAmPm.getSelectedItem()
                    + " to " + endHour.getSelectedItem() + ":" + endMin.getSelectedItem() + " " + endAmPm.getSelectedItem();

            String[] rawRolls = absentRolls.split("[, ]+");
            List<Integer> rollNumbers = new ArrayList<>();
            for (String roll : rawRolls) {
                if (!roll.trim().isEmpty()) {
                    try {
                        rollNumbers.add(Integer.parseInt(roll.trim()));
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(null, "Invalid roll number: " + roll);
                        return;
                    }
                }
            }

            if (rollNumbers.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please enter at least one roll number.");
                return;
            }

            ArrayList<Object[]> absentList = new ArrayList<>();

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/attendence", "root", "$hubham2005Dec12")) {
                String placeholders = String.join(",", Collections.nCopies(rollNumbers.size(), "?"));
                String sql = "SELECT roll, name FROM fea WHERE roll IN (" + placeholders + ") ORDER BY roll ASC";

                try (PreparedStatement pst = con.prepareStatement(sql)) {
                    for (int i = 0; i < rollNumbers.size(); i++) {
                        pst.setInt(i + 1, rollNumbers.get(i));
                    }

                    ResultSet rs = pst.executeQuery();
                    while (rs.next()) {
                        Object[] row = {rs.getInt("roll"), rs.getString("name")};
                        absentList.add(row);
                        model.addRow(row);
                    }

                    Object[][] absentStudents = absentList.toArray(new Object[0][0]);
                    new AbsentStudentReport(subject, date, time, username1, absentStudents, username);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        backButton.addActionListener(a -> new Div(username));

        setVisible(true);
    }

    private void resizeComponents() {
        int w = getWidth();
        int h = getHeight();
        int centerX = w / 2;
        int baseY = 40;

        Component[] comps = getContentPane().getComponents();
        int i = 0;
        comps[i++].setBounds(centerX - 300, baseY, 600, 30); // Title
        comps[i++].setBounds(centerX - 400, baseY + 50, 150, 30); // Roll label
        comps[i++].setBounds(centerX - 250, baseY + 50, 150, 30); // Roll input
        comps[i++].setBounds(centerX - 90, baseY + 50, 100, 30); // Subject label
        comps[i++].setBounds(centerX + 10, baseY + 50, 150, 30); // Subject input
        comps[i++].setBounds(centerX + 170, baseY + 50, 80, 30); // Date label
        comps[i++].setBounds(centerX + 250, baseY + 50, 150, 30); // Date chooser

        comps[i++].setBounds(centerX - 400, baseY + 100, 80, 30); // Time label
        comps[i++].setBounds(centerX - 320, baseY + 100, 60, 30);
        comps[i++].setBounds(centerX - 260, baseY + 100, 60, 30);
        comps[i++].setBounds(centerX - 200, baseY + 100, 60, 30);
        comps[i++].setBounds(centerX - 140, baseY + 100, 60, 30);
        comps[i++].setBounds(centerX - 80, baseY + 100, 60, 30);
        comps[i++].setBounds(centerX - 20, baseY + 100, 60, 30);

        comps[i++].setBounds(centerX + 60, baseY + 100, 120, 30); // Search
        comps[i++].setBounds(centerX + 200, baseY + 100, 120, 30); // Back

        comps[i].setBounds(centerX - 400, baseY + 160, 800, h - (baseY + 200)); // Table scroll
    }
}



class Attendance {
    public static void main(String[] args) {
        // Validation check for user name
        String username1 = JOptionPane.showInputDialog("Enter your name:");
        if (username1 != null && !username1.trim().isEmpty()) {
            new Table1(username1, "");
        } else {
            JOptionPane.showMessageDialog(null, "Username cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
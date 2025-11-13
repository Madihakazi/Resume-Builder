package com.resume.builder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileOutputStream;
import java.sql.ResultSet;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

public class ResumeBuilder extends JFrame {
    private JTextField fullnameField, emailField, phoneField;
    private JTextArea skillsArea, experienceArea, educationArea;
    private JButton saveButton, exportButton;
    private ResumeDAO resumeDAO;
    private int userId;

    public ResumeBuilder(String username) {
        resumeDAO = new ResumeDAO();
        UserDAO userDAO = new UserDAO();
        this.userId = userDAO.getUserId(username);

        setTitle("Resume Builder - " + username);
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Resume Builder", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        fullnameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        skillsArea = new JTextArea(3, 20);
        experienceArea = new JTextArea(3, 20);
        educationArea = new JTextArea(3, 20);

        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(fullnameField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(new JLabel("Skills:"));
        formPanel.add(new JScrollPane(skillsArea));
        formPanel.add(new JLabel("Experience:"));
        formPanel.add(new JScrollPane(experienceArea));
        formPanel.add(new JLabel("Education:"));
        formPanel.add(new JScrollPane(educationArea));

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("💾 Save Resume");
        exportButton = new JButton("📄 Export to PDF");
        buttonPanel.add(saveButton);
        buttonPanel.add(exportButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load existing resume data if available
        loadExistingResume();

        saveButton.addActionListener(this::saveResume);
        exportButton.addActionListener(this::exportToPDF);
    }

    private void loadExistingResume() {
        try {
            ResultSet rs = resumeDAO.getResumeByUserId(userId);
            if (rs != null && rs.next()) {
                fullnameField.setText(rs.getString("fullname"));
                emailField.setText(rs.getString("email"));
                phoneField.setText(rs.getString("phone"));
                skillsArea.setText(rs.getString("skills"));
                experienceArea.setText(rs.getString("experience"));
                educationArea.setText(rs.getString("education"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveResume(ActionEvent e) {
        String fullname = fullnameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String skills = skillsArea.getText();
        String experience = experienceArea.getText();
        String education = educationArea.getText();

        boolean saved = resumeDAO.updateResume(userId, fullname, email, phone, skills, experience, education);
        if (!saved) {
            saved = resumeDAO.saveResume(userId, fullname, email, phone, skills, experience, education);
        }

        if (saved) {
            JOptionPane.showMessageDialog(this, "Resume saved successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Error saving resume!");
        }
    }

    private void exportToPDF(ActionEvent e) {
        try {
            Document document = new Document();
            String fileName = "Resume_" + fullnameField.getText().replace(" ", "_") + ".pdf";
            PdfWriter.getInstance(document, new FileOutputStream(fileName));

            document.open();
            document.add(new Paragraph("Resume"));
            document.add(new Paragraph("----------------------------"));
            document.add(new Paragraph("Full Name: " + fullnameField.getText()));
            document.add(new Paragraph("Email: " + emailField.getText()));
            document.add(new Paragraph("Phone: " + phoneField.getText()));
            document.add(new Paragraph("Skills: " + skillsArea.getText()));
            document.add(new Paragraph("Experience: " + experienceArea.getText()));
            document.add(new Paragraph("Education: " + educationArea.getText()));
            document.close();

            JOptionPane.showMessageDialog(this, "PDF exported successfully: " + fileName);
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error exporting PDF!");
        }
    }
}
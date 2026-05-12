/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mscarter;
import java.sql.*;
import javax.swing.DefaultListModel;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Dell Inspiron 14
 */
public class MainFrame extends javax.swing.JFrame {

    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        initComponents();

    }
    private boolean studentsloaded1= false;
    private boolean studentsloaded2= false;
    private boolean studentsloaded3= false;
    private boolean studentsloaded4= false;
    private boolean studentsloaded5= false;
    
    private void class_1 (){
        if (studentsloaded1)return;
        DefaultListModel<String> model = new DefaultListModel<>();
        model.clear();
        try { Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/ms.carter_db",
        "root",
        "Spiderguy02*"
    );
    String sql = "SELECT first_name, last_name FROM students s JOIN student_class sc ON sc.student_id= s.student_id WHERE sc.class_id=1";
    PreparedStatement pst = con.prepareStatement(sql);
    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
       String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
       model.addElement(fullName);
    }
    jList1.setModel(model);

    studentsloaded1=true;

} catch (Exception e) {
    e.printStackTrace();
}
    }
    private void class_2 (){
        DefaultListModel<String> model = new DefaultListModel<>();
        try { Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/ms.carter_db",
        "root",
        "Spiderguy02*"
    );

    String sql = "SELECT first_name, last_name FROM students s JOIN student_class sc ON sc.student_id= s.student_id WHERE sc.class_id=2";
    PreparedStatement pst = con.prepareStatement(sql);
    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
        model.addElement(fullName);
    }
    jList2.setModel(model);

    studentsloaded2=true;

} catch (Exception e) {
    e.printStackTrace();
}
    }
    private void class_3 (){
        DefaultListModel<String> model = new DefaultListModel<>();
        try { Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/ms.carter_db",
        "root",
        "Spiderguy02*"
    );

    String sql = "SELECT first_name, last_name FROM students s JOIN student_class sc ON sc.student_id= s.student_id WHERE sc.class_id=3";
    PreparedStatement pst = con.prepareStatement(sql);
    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
        model.addElement(fullName);
    }
    jList3.setModel(model);

    studentsloaded3=true;

} catch (Exception e) {
    e.printStackTrace();
}
    }
    private void class_4 (){
        DefaultListModel<String> model = new DefaultListModel<>();
        try { Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/ms.carter_db",
        "root",
        "Spiderguy02*"
    );

    String sql = "SELECT first_name, last_name FROM students s JOIN student_class sc ON sc.student_id= s.student_id WHERE sc.class_id=4";
    PreparedStatement pst = con.prepareStatement(sql);
    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
        model.addElement(fullName);
    }
    jList4.setModel(model);

    studentsloaded4=true;

} catch (Exception e) {
    e.printStackTrace();
}
    }
    private void class_5 (){
        DefaultListModel<String> model = new DefaultListModel<>();
        try { Connection con = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/ms.carter_db",
        "root",
        "Spiderguy02*"
    );

    String sql = "SELECT first_name, last_name FROM students s JOIN student_class sc ON sc.student_id= s.student_id WHERE sc.class_id=5";
    PreparedStatement pst = con.prepareStatement(sql);
    ResultSet rs = pst.executeQuery();

    while (rs.next()) {
        String fullName = rs.getString("first_name") + " " + rs.getString("last_name");
        model.addElement(fullName);
    }
    jList5.setModel(model);

    studentsloaded5=true;

} catch (Exception e) {
    e.printStackTrace();
}
    }
    private boolean lastNameExists() {

    String sql = "SELECT COUNT(*) FROM students WHERE last_name = ?";

    try (Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/ms.carter_db",
            "root",
            "Spiderguy02*");
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, lastNameEntry.getText().trim());
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0; // true if found
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        studentInfoButton = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lastNameEntry = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        errorMsg2 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jScrollPane6 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jScrollPane7 = new javax.swing.JScrollPane();
        jList2 = new javax.swing.JList<>();
        jScrollPane8 = new javax.swing.JScrollPane();
        jList3 = new javax.swing.JList<>();
        jScrollPane9 = new javax.swing.JScrollPane();
        jList4 = new javax.swing.JList<>();
        jScrollPane10 = new javax.swing.JScrollPane();
        jList5 = new javax.swing.JList<>();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        studentInfoButton.setText("Student Info & Grades");
        studentInfoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentInfoButtonActionPerformed(evt);
            }
        });

        jButton3.setText("Missing Assignments");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel1.setText("Teacher: Ms.Carter");

        jLabel2.setText("Grade: 5");

        jLabel4.setText("Student Last Name:");

        errorMsg2.setText("          ");

        jTabbedPane1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jTabbedPane1StateChanged(evt);
            }
        });

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane6.setViewportView(jList1);

        jTabbedPane1.addTab("Class 1", jScrollPane6);

        jList2.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane7.setViewportView(jList2);

        jTabbedPane1.addTab("Class 2", jScrollPane7);

        jList3.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane8.setViewportView(jList3);

        jTabbedPane1.addTab("Class 3", jScrollPane8);

        jList4.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane9.setViewportView(jList4);

        jTabbedPane1.addTab("Class 4", jScrollPane9);

        jList5.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane10.setViewportView(jList5);

        jTabbedPane1.addTab("Class 5", jScrollPane10);

        jButton4.setText("Final Grades");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 11, Short.MAX_VALUE)
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 307, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(72, 72, 72)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jButton3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4)
                                    .addComponent(studentInfoButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lastNameEntry, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(errorMsg2)
                                .addContainerGap())))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lastNameEntry, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(errorMsg2)
                        .addGap(14, 14, 14)
                        .addComponent(studentInfoButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton4)
                        .addGap(58, 58, 58))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addGap(32, 32, 32))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void studentInfoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentInfoButtonActionPerformed
        // TODO add your handling code here:
        if (lastNameExists()) {
        String lastNames = lastNameEntry.getText();
        studentInfo info= new studentInfo(lastNames);
        info.setVisible(true);
    } else {
        errorMsg2.setText("Invalid Last Name");
    }
        
    }//GEN-LAST:event_studentInfoButtonActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        MissingAssignments missed= new MissingAssignments();
        missed.setVisible(true);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTabbedPane1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jTabbedPane1StateChanged
        // TODO add your handling code here:
        if (jTabbedPane1.getSelectedComponent() == jScrollPane6) {
    class_1();
}
        if (jTabbedPane1.getSelectedComponent() == jScrollPane7) {
    class_2();
}
        if (jTabbedPane1.getSelectedComponent() == jScrollPane8) {
    class_3();
}

        if (jTabbedPane1.getSelectedComponent() == jScrollPane9) {
    class_4();
}
        if (jTabbedPane1.getSelectedComponent() == jScrollPane10) {
    class_5();
}
    }//GEN-LAST:event_jTabbedPane1StateChanged

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        FinalGrades grades = new FinalGrades();
        grades.setVisible(true);
    }//GEN-LAST:event_jButton4ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel errorMsg2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JList<String> jList1;
    private javax.swing.JList<String> jList2;
    private javax.swing.JList<String> jList3;
    private javax.swing.JList<String> jList4;
    private javax.swing.JList<String> jList5;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField lastNameEntry;
    private javax.swing.JButton studentInfoButton;
    // End of variables declaration//GEN-END:variables
}

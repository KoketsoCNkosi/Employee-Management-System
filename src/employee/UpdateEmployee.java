package employee.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener {

    JTextField tffname, tflname, tfemail, tfdesignation, tfdepartment, tfstartingdate, tfemergencycontact, tfphone;
    JLabel lblgender, lbldob, lblempId;
    JButton update, back;
    String empId;

    UpdateEmployee(String empId) {
        this.empId = empId;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Update Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);

        JLabel labelname = new JLabel("First Name");
        labelname.setBounds(50, 150, 150, 30);
        labelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelname);

        tffname = new JTextField();
        tffname.setBounds(200, 150, 150, 30);
        add(tffname);

        JLabel labellname = new JLabel("Last Name");
        labellname.setBounds(400, 150, 150, 30);
        labellname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labellname);

        tflname = new JTextField();
        tflname.setBounds(600, 150, 150, 30);
        add(tflname);

        JLabel labelgender = new JLabel("Gender");
        labelgender.setBounds(50, 200, 150, 30);
        labelgender.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelgender);

        lblgender = new JLabel();
        lblgender.setBounds(200, 200, 150, 30);
        add(lblgender);

        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(400, 200, 150, 30);
        labeldob.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldob);

        lbldob = new JLabel();
        lbldob.setBounds(600, 200, 150, 30);
        add(lbldob);

        JLabel labelphone = new JLabel("Phone");
        labelphone.setBounds(50, 300, 150, 30);
        labelphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelphone);

        tfphone = new JTextField();
        tfphone.setBounds(200, 300, 150, 30);
        add(tfphone);

        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(400, 300, 150, 30);
        labelemail.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelemail);

        tfemail = new JTextField();
        tfemail.setBounds(600, 300, 150, 30);
        add(tfemail);

        JLabel labeldesignation = new JLabel("Designation");
        labeldesignation.setBounds(400, 350, 150, 30);
        labeldesignation.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldesignation);

        tfdesignation = new JTextField();
        tfdesignation.setBounds(600, 350, 150, 30);
        add(tfdesignation);

        JLabel labeldepartment = new JLabel("Department");
        labeldepartment.setBounds(50, 400, 150, 30);
        labeldepartment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldepartment);

        tfdepartment = new JTextField();
        tfdepartment.setBounds(200, 400, 150, 30);
        add(tfdepartment);

        JLabel labelstartingdate = new JLabel("Starting Date");
        labelstartingdate.setBounds(400, 400, 150, 30);
        labelstartingdate.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelstartingdate);

        tfstartingdate = new JTextField();
        tfstartingdate.setBounds(600, 400, 150, 30);
        add(tfstartingdate);

        JLabel labelemergencycontact = new JLabel("Emergency Contact");
        labelemergencycontact.setBounds(50, 450, 150, 30);
        labelemergencycontact.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelemergencycontact);

        tfemergencycontact = new JTextField();
        tfemergencycontact.setBounds(200, 450, 150, 30);
        add(tfemergencycontact);

        JLabel labelempId = new JLabel("Employee ID");
        labelempId.setBounds(400, 450, 150, 30);
        labelempId.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelempId);

        lblempId = new JLabel();
        lblempId.setBounds(600, 450, 150, 30);
        add(lblempId);

        try {
            Conn c = new Conn();
            String query = "select * from employee where empId = '" + empId + "'";
            ResultSet rs = c.s.executeQuery(query);
            while (rs.next()) {
                tffname.setText(rs.getString("fname"));
                tflname.setText(rs.getString("lname"));
                lblgender.setText(rs.getString("gender"));
                lbldob.setText(rs.getString("dob"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                lblempId.setText(rs.getString("empId"));
                tfdesignation.setText(rs.getString("designation"));
                tfdepartment.setText(rs.getString("department"));
                tfstartingdate.setText(rs.getString("startingdate"));
                tfemergencycontact.setText(rs.getString("emergencycontact"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        update = new JButton("Update Details");
        update.setBounds(250, 550, 150, 40);
        update.addActionListener(this);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        add(update);

        back = new JButton("Back");
        back.setBounds(450, 550, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);

        setSize(900, 700);
        setLocation(300, 50);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == update) {
            String fname = tffname.getText();
            String lname = tflname.getText();
            String gender = lblgender.getText();
            String dob = lbldob.getText();
            String phone = tfphone.getText();
            String email = tfemail.getText();
            String designation = tfdesignation.getText();
            String department = tfdepartment.getText();
            String startingdate = tfstartingdate.getText();
            String emergencycontact = tfemergencycontact.getText();

            try {
                Conn conn = new Conn();
                String query = "update employee set fname = '" + fname + "', lname = '" + lname + "', gender = '" + gender + "', dob = '" + dob + "', phone = '" + phone + "', email = '" + email + "', designation = '" + designation + "', department = '" + department + "', startingdate = '" + startingdate + "', emergencycontact = '" + emergencycontact + "' where empId = '" + empId + "'";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details updated successfully");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}

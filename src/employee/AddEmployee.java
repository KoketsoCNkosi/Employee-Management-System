package employee.management.system;

import java.awt.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;
import java.awt.event.*;

public class AddEmployee extends JFrame implements ActionListener{
    
    Random ran = new Random();
    int number = ran.nextInt(999999);
    
    JTextField tfname, tflname, tfemail, tfdesignation, tfemergencycontact, tfphone;
    JComboBox<String> cbgender, cbdepartment;
    JDateChooser dcdob, dcstartingdate;
    JLabel lblempId;
    JButton add, back;
    
    AddEmployee() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);
        
        JLabel lblempIdLabel = new JLabel("Employee ID");
        lblempIdLabel.setBounds(50, 100, 150, 30);
        lblempIdLabel.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblempIdLabel);
        
        lblempId = new JLabel("" + number);
        lblempId.setBounds(200, 100, 150, 30);
        lblempId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblempId);
        
        JLabel labelfname = new JLabel("First Name");
        labelfname.setBounds(50, 150, 150, 30);
        labelfname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelfname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);
        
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
        
        String genders[] = {"Select Gender", "Male", "Female", "Other"};
        cbgender = new JComboBox<>(genders);
        cbgender.setBackground(Color.WHITE);
        cbgender.setBounds(200, 200, 150, 30);
        add(cbgender);
        
        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(400, 200, 150, 30);
        labeldob.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldob);
        
        dcdob = new JDateChooser();
        dcdob.setBounds(600, 200, 150, 30);
        add(dcdob);
        
        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(50, 250, 150, 30);
        labelemail.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 250, 150, 30);
        add(tfemail);
        
        JLabel labeldesignation = new JLabel("Designation");
        labeldesignation.setBounds(400, 250, 150, 30);
        labeldesignation.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldesignation);
        
        tfdesignation = new JTextField();
        tfdesignation.setBounds(600, 250, 150, 30);
        add(tfdesignation);
        
        JLabel labeldepartment = new JLabel("Department");
        labeldepartment.setBounds(50, 300, 150, 30);
        labeldepartment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldepartment);
        
        String departments[] = {"Select Department", "HR", "Finance", "IT", "Sales", "Marketing"};
        cbdepartment = new JComboBox<>(departments);
        cbdepartment.setBackground(Color.WHITE);
        cbdepartment.setBounds(200, 300, 150, 30);
        add(cbdepartment);
        
        JLabel labelstartingdate = new JLabel("Starting Date");
        labelstartingdate.setBounds(400, 300, 150, 30);
        labelstartingdate.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelstartingdate);
        
        dcstartingdate = new JDateChooser();
        dcstartingdate.setBounds(600, 300, 150, 30);
        add(dcstartingdate);
        
        JLabel labelemergencycontact = new JLabel("Emergency Contact");
        labelemergencycontact.setBounds(50, 350, 150, 30);
        labelemergencycontact.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelemergencycontact);
        
        tfemergencycontact = new JTextField();
        tfemergencycontact.setBounds(200, 350, 150, 30);
        add(tfemergencycontact);
        
        JLabel labelphone = new JLabel("Phone");
        labelphone.setBounds(400, 350, 150, 30);
        labelphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 350, 150, 30);
        add(tfphone);
        
        add = new JButton("Add Details");
        add.setBounds(250, 450, 150, 40);
        add.addActionListener(this);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(450, 450, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        
        setSize(900, 600);
        setLocation(300, 50);
        setVisible(true);
    }
    
    @Override
     public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            String empId = lblempId.getText();
            String fname = tfname.getText();
            String lname = tflname.getText();
            String gender = (String) cbgender.getSelectedItem();
            String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
            String email = tfemail.getText();
            String designation = tfdesignation.getText();
            String department = (String) cbdepartment.getSelectedItem();
            String startingdate = ((JTextField) dcstartingdate.getDateEditor().getUiComponent()).getText();
            String emergencycontact = tfemergencycontact.getText();
            String phone = tfphone.getText();
            
            try {
                Conn conn = new Conn();
                String query = "insert into employee('"+empId+"', '"+fname+"', '"+lname+"', '"+gender+"', '"+dob+"', '"+email+"', '"+designation+"', '"+department+"', '"+startingdate+"', '"+emergencycontact+"', '"+phone+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Details added successfully");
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
        new AddEmployee();
    }
}

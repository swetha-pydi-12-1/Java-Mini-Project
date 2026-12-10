import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

class Worker extends JFrame implements ActionListener {

    private JLabel Name, Age, Mobile, Address, Occupation, Availability;

    private JTextField name, age, mobile, addr;

    private JComboBox<String> jcb, statusbox;

    JButton Submit;

    public Worker() {

        setTitle("Worker Registration");
        setLayout(new GridLayout(7, 2, 5, 5));

        Name = new JLabel("Name:");
        name = new JTextField();

        Age = new JLabel("Age:");
        age = new JTextField();

        Mobile = new JLabel("Mobile Number:");
        mobile = new JTextField();

        Address = new JLabel("Address:");
        addr = new JTextField();

        String[] occu = {
            "Farmer", "Carpenter", "Mason", "Potter", "Cook"
        };

        Occupation = new JLabel("Occupation:");
        jcb = new JComboBox<>(occu);

        Availability = new JLabel("Availability:");

        String[] status = {"Available", "Busy"};
        statusbox = new JComboBox<>(status);

        Submit = new JButton("Submit");
        Submit.addActionListener(this);

        add(Name);
        add(name);

        add(Age);
        add(age);

        add(Mobile);
        add(mobile);

        add(Address);
        add(addr);

        add(Occupation);
        add(jcb);

        add(Availability);
        add(statusbox);

        add(new JLabel(""));
        add(Submit);

        setSize(450, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String workerName = name.getText().trim();
        String ageText = age.getText().trim();
        String mobileNo = mobile.getText().trim();
        String address = addr.getText().trim();

        // Name validation
        if (workerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter worker name");
            return;
        }

        // Age validation
        int workerAge;

        try {
            workerAge = Integer.parseInt(ageText);

            if (workerAge <= 0 || workerAge > 120) {
                JOptionPane.showMessageDialog(this, "Enter a valid age");
                return;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number");
            return;
        }

        // Mobile number validation
        if (!mobileNo.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(
                this,
                "Invalid mobile number! Enter exactly 10 digits"
            );
            return;
        }

        // Address validation
        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter address");
            return;
        }

        String selectedOccupation =
            (String) jcb.getSelectedItem();

        String selectedop =
            (String) statusbox.getSelectedItem();

        String Workerdata =
            "Name:" + workerName + "\n" +
            "Age:" + workerAge + "\n" +
            "Mobile Number:" + mobileNo + "\n" +
            "Address:" + address + "\n" +
            "Occupation:" + selectedOccupation + "\n" +
            "Availability:" + selectedop + "\n" +
            "-----------------\n";

        // Store worker details
        try (FileWriter fw =
                 new FileWriter("Workerdetails.txt", true)) {

            fw.write(Workerdata);

            JOptionPane.showMessageDialog(
                this,
                "Worker Registered Successfully!"
            );

            // Clear fields
            name.setText("");
            age.setText("");
            mobile.setText("");
            addr.setText("");

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Error while saving worker details: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Worker());
    }
}

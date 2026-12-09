import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
 class Worker extends JFrame implements ActionListener{
   private JLabel Name,Age,Mobile,Address,Occupation,Availability;
   private JTextField name,age,mobile,addr;
   private JComboBox<String> jcb,statusbox;
    JButton Submit;
    public Worker(){
        setLayout(new GridLayout(7,2));
        Name=new JLabel("Name:");
        name=new JTextField();
        Age=new JLabel("Age");
        age=new JTextField();
        Mobile=new JLabel("Mobile Number");
        mobile=new JTextField();
        Address=new JLabel("Address");
        addr=new JTextField("Enter your vill,dist,state");
        String[] occu={"Farmer","Carpenter","Mason","Potter","Cook"};
        Occupation=new JLabel("Occupation");
        jcb=new JComboBox<>(occu);
        Availability=new JLabel("Availability");
        String[] status={"Available","Busy"};
        statusbox=new JComboBox<>(status);
        Submit=new JButton("Submit"); 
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
        setTitle("Worker Registration");
        setSize(400,200);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
}
      public void actionPerformed(ActionEvent e) {
        String mobileNo=mobile.getText();
        if(mobileNo.length()!=10 || !mobileNo.matches("\\d+")) {
            JOptionPane.showMessageDialog(this,"Invalid mobile Number! Enter exactly 10 digits");
        }
        else{
            JOptionPane.showMessageDialog(this,"Worker Registered Successfully");
        }     
        String selectedOccupation=(String)jcb.getSelectedItem();
        String selectedop=(String)statusbox.getSelectedItem();
        String Workerdata="Name:"+name.getText()+"\n"+
        "Age:"+age.getText()+"\n"+
        "Mobile Number:"+mobile.getText()+"\n"+
        "Address:"+addr.getText()+"\n"+
        "Occupation:"+selectedOccupation+"\n"+
        "Availability:"+selectedop+"\n"+
        "_________________\n";
        if(mobileNo.length()==10 && mobileNo.matches("\\d+")){
        try {
            FileWriter fw=new FileWriter("Workerdetails.txt",true);
            fw.write(Workerdata);
            fw.close();
            JOptionPane.showMessageDialog(this,"Worker information stored Successfully");
        } 
        catch(IOException ex){
            System.out.println("Error while savimg file");
        }
        } 
      }
    public static void main(String[] args) {
        new Worker();
    }
 }

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
class SearchDet extends JFrame implements ActionListener{
    JLabel Occupation;
    JTextField Occup;
    JButton Submit;
    public SearchDet(){
    setLayout(new GridLayout(2,2));
    Occupation=new JLabel("Occupation");
    Occup=new JTextField();
    Submit=new JButton("Submit");
    add(Occupation);
    add(Occup);
    add(new JLabel(""));
    add(Submit);
    Submit.addActionListener(this);
    setTitle("Worker Search");
    setSize(400,300);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
     public void actionPerformed(ActionEvent e){
        System.out.println("Button");
        String text=Occup.getText();
        try{
        BufferedReader br=new BufferedReader(new FileReader("Workerdetails.txt"));
        String storedoccup=br.readLine();
        while(storedoccup!=null)
        {
           if(storedoccup.startsWith("Occupation:")){
            String occ=storedoccup.substring(11).trim();
            if(text.equalsIgnoreCase(occ)){
                System.out.println(occ);
                System.out.println(text);
            try {
                FileReader fr=new FileReader("Workerdetails.txt");
                int i=0;
                while((i=fr.read())!=-1){
                    System.out.print((char)i);
                    }
            } 
            catch (Exception ex) {}
            }
        }
            storedoccup=br.readLine();
        }
        }
    catch(IOException ec){}
    }
       public static void main(String[] args) {
        new SearchDet();
    }
}
import java.awt.*;
import javax.swing.*;
class HomePage extends JFrame{
    JButton Workerreg,Workprov;
    JLabel lm;
    public HomePage(){
    setLayout(new GridLayout(2,2));
    lm=new JLabel("Labour Mangement");
    add(new JLabel());
    add(lm);
    Workerreg=new JButton("Worker Registration");
    Workprov=new JButton("Work Provider");
    add(Workerreg);
    add(Workprov);
    setSize(300,200);
    setVisible(true);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        new HomePage();
    }
}
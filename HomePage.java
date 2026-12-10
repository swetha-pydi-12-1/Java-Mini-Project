import java.awt.*;
import javax.swing.*;

class HomePage extends JFrame {

    JButton Workerreg, Workprov;
    JLabel lm;

    public HomePage() {

        setTitle("Labour Management System");
        setLayout(new GridLayout(2, 2, 10, 10));

        lm = new JLabel("Labour Management", JLabel.CENTER);

        Workerreg = new JButton("Worker Registration");
        Workprov = new JButton("Work Provider");

        add(new JLabel(""));
        add(lm);
        add(Workerreg);
        add(Workprov);

        Workerreg.addActionListener(e -> {
            new Worker();
        });

        Workprov.addActionListener(e -> {
            new SearchDet();
        });

        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomePage());
    }
}

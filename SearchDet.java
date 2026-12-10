import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

class SearchDet extends JFrame implements ActionListener {

    JLabel Occupation;
    JTextField Occup;
    JButton Submit;

    JTextArea result;

    public SearchDet() {

        setTitle("Worker Search");
        setLayout(new BorderLayout(10, 10));

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));

        Occupation = new JLabel("Occupation:");
        Occup = new JTextField();

        Submit = new JButton("Submit");

        panel.add(Occupation);
        panel.add(Occup);
        panel.add(new JLabel(""));
        panel.add(Submit);

        result = new JTextArea();
        result.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(result), BorderLayout.CENTER);

        Submit.addActionListener(this);

        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String searchText = Occup.getText().trim();

        if (searchText.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Enter an occupation to search"
            );
            return;
        }

        result.setText("");

        StringBuilder workerRecord = new StringBuilder();
        StringBuilder matchedWorkers = new StringBuilder();

        boolean found = false;

        try (BufferedReader br =
                 new BufferedReader(
                     new FileReader("Workerdetails.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                // End of one worker record
                if (line.trim().matches("[-_]{5,}")) {
                    String record = workerRecord.toString();

                    // Check occupation
                    for (String data : record.split("\n")) {

                        if (data.startsWith("Occupation:")) {

                            String occ =
                                data.substring("Occupation:".length()).trim();

                            if (searchText.equalsIgnoreCase(occ)) {

                                matchedWorkers.append(record);
                                matchedWorkers.append("\n");

                                found = true;
                            }

                            break;
                        }
                    }

                    workerRecord.setLength(0);

                } else {

                    workerRecord.append(line).append("\n");
                }
            }

            // Check the last record if there is no separator
            if (workerRecord.length() > 0) {

                String record = workerRecord.toString();

                for (String data : record.split("\n")) {

                    if (data.startsWith("Occupation:")) {

                        String occ =
                            data.substring("Occupation:".length()).trim();

                        if (searchText.equalsIgnoreCase(occ)) {

                            matchedWorkers.append(record);
                            matchedWorkers.append("\n");

                            found = true;
                        }

                        break;
                    }
                }
            }

            if (found) {

                result.setText(matchedWorkers.toString());

            } else {

                result.setText("No workers found for: " + searchText);
            }

        } catch (FileNotFoundException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Workerdetails.txt file not found!"
            );

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Error reading file: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchDet());
    }
}

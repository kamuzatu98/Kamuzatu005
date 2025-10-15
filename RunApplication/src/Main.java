//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {


    public static class RunApplication extends JFrame {
        private JTextField BatsmansField;
        private JTextField StadiumField;
        private JTextField RunscoredField;
        private JTextArea OutPutArea;
        private JButton ReportButton;
        private JButton SaveButton;
        private JButton ReadButton;

        public RunApplication() {
            setTitle("Cricket Runs Scored Application");
            setSize(500, 400);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new BorderLayout(10, 10));

            // Input panel
            JPanel InputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
            InputPanel.setBorder(BorderFactory.createTitledBorder("Enter Cricket Details"));

            InputPanel.add(new JLabel("Cricketer Name:"));
            BatsmansField = new JTextField();
            InputPanel.add(BatsmansField);

            InputPanel.add(new JLabel("Stadium:"));
            StadiumField = new JTextField();
            InputPanel.add(StadiumField);

            InputPanel.add(new JLabel("Runs Scored:"));
            RunscoredField = new JTextField();
            InputPanel.add(RunscoredField);

            // Buttons panel
            JPanel ButtonPanel = new JPanel(new FlowLayout());
            ReportButton = new JButton("Generate Report");
            SaveButton = new JButton("Save To File");
            ReadButton = new JButton("Read From File");

            ButtonPanel.add(ReadButton);
            ButtonPanel.add(SaveButton);
            ButtonPanel.add(ReportButton);

            // Output area
            OutPutArea = new JTextArea(8, 40);
            OutPutArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(OutPutArea);
            scrollPane.setBorder(BorderFactory.createTitledBorder("Output"));

            // Add to frame
            add(InputPanel, BorderLayout.NORTH);
            add(ButtonPanel, BorderLayout.CENTER);
            add(scrollPane, BorderLayout.SOUTH);

            // === Action Listeners ===
            ReportButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        String Batsman = BatsmansField.getText();
                        String Stadium = StadiumField.getText();
                        int RunsScored = Integer.parseInt(RunscoredField.getText());

                        CricketRunsScored cricketRunsScored = new CricketRunsScored(Batsman, Stadium, RunsScored);
                        OutPutArea.setText(cricketRunsScored.printReport());
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number for runs", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            SaveButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        String Batsman = BatsmansField.getText();
                        String Stadium = StadiumField.getText();
                        int RunsScored = Integer.parseInt(RunscoredField.getText());

                        CricketRunsScored cricketRunsScored = new CricketRunsScored(Batsman, Stadium, RunsScored);
                        cricketRunsScored.saveToFile();
                        JOptionPane.showMessageDialog(null, "Data successfully saved to file", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number for runs", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

            ReadButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        CricketRunsScored cricketRunsScored = new CricketRunsScored("", "", 0);
                        String data = cricketRunsScored.readFromFile();
                        OutPutArea.setText(data);
                        JOptionPane.showMessageDialog(null, "Data successfully read from file", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Error reading from file", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(() -> new RunApplication().setVisible(true));
        }
    }
}


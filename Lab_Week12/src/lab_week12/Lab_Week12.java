
package lab_week12;
import javax.swing.*;
import java.awt.*;

class StopWatch extends JFrame {

    private JLabel timeLabel;
    private JTextArea recordArea;

    private int seconds = 0;
    private int recordNumber = 1;

    public StopWatch() {

        setTitle("Stopwatch");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        timeLabel = new JLabel("00:00", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));

        add(timeLabel, BorderLayout.NORTH);

        recordArea = new JTextArea();
        recordArea.setEditable(false);

        add(new JScrollPane(recordArea), BorderLayout.CENTER);

        JPanel panel = new JPanel();

        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton recordButton = new JButton("Record");
        JButton restartButton = new JButton("Restart");

        panel.add(startButton);
        panel.add(stopButton);
        panel.add(recordButton);
        panel.add(restartButton);

        add(panel, BorderLayout.SOUTH);

        Timer timer = new Timer(1000, e -> {

            seconds++;

            int minutes = seconds / 60;
            int remainingSeconds = seconds % 60;

            timeLabel.setText(String.format("%02d:%02d",
                    minutes, remainingSeconds));
        });

        startButton.addActionListener(e -> {
            if (!timer.isRunning()) {
                timer.start();
            }
        });

        stopButton.addActionListener(e -> {
            timer.stop();
        });

        recordButton.addActionListener(e -> {
            recordArea.append(recordNumber + "  "
                    + timeLabel.getText() + "\n");

            recordNumber++;
        });

        restartButton.addActionListener(e -> {

            timer.stop();

            seconds = 0;
            recordNumber = 1;

            timeLabel.setText("00:00");
            recordArea.setText("");

            timer.start();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
public class Lab_Week12 {
    public static void main(String[] args) {
         new StopWatch();
    }
    
}


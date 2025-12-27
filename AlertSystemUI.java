import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AlertSystemUI extends JFrame implements ActionListener {

    JTextArea outputArea;
    JButton generateButton;

    Character eleven, mike, dustin;
    EventGenerator generator;
    AlertSystem alertSystem;

    public AlertSystemUI() {

        // Window settings
        setTitle("Upside Down Alert System");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create objects
        eleven = new Character("Eleven", 90, "Telekinetic");
        mike = new Character("Mike", 60, "Leader");
        dustin = new Character("Dustin", 50, "Strategist");

        generator = new EventGenerator();
        alertSystem = new AlertSystem();

        // Text area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Button
        generateButton = new JButton("Generate Event");
        generateButton.addActionListener(this);
        add(generateButton, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Event event = generator.generateEvent();

        Character assigned = eleven;
        if (event.getDifficultyLevel() < 60) {
            assigned = dustin;
        } else if (event.getDifficultyLevel() < 80) {
            assigned = mike;
        }

        // Display output
        outputArea.setText("");
        outputArea.append("UPSIDE DOWN ALERT\n");
        outputArea.append("-------------------------\n");
        outputArea.append("Event       : " + event.getEventName() + "\n");
        outputArea.append("Location    : " + event.getLocation() + "\n");
        outputArea.append("Difficulty  : " + event.getDifficultyLevel() + "\n\n");

        outputArea.append("Assigned Character : " + assigned.getName() + "\n");
        outputArea.append("Character Power    : " + assigned.getPowerLevel() + "\n\n");

        if (assigned.getPowerLevel() >= event.getDifficultyLevel()) {
            outputArea.append("Mission Status : SUCCESS\n");
            outputArea.append("Hawkins is safe.\n");
        } else {
            outputArea.append("Mission Status : FAILED\n");
            outputArea.append("Danger level increasing.\n");
        }
    }

    public static void main(String[] args) {
        new AlertSystemUI();
    }
}

import javax.swing.*;
import java.awt.*;

public class TrafficLightSimulator {
    public static void main(String[] args) {
        JFrame f = new JFrame("Traffic Light Simulator");
        JLabel msg = new JLabel(" ", JLabel.CENTER);
        msg.setFont(new Font("Arial", Font.BOLD, 45));

        JPanel p = new JPanel();
        ButtonGroup g = new ButtonGroup();
        String[] n = {"Red", "Yellow", "Green"}, t = {"STOP", "READY", "GO"};
        Color[] c = {Color.RED, Color.YELLOW, Color.GREEN};

        for (int i = 0; i < 3; i++) {
            int k = i;
            JRadioButton b = new JRadioButton(n[i]);
            b.addActionListener(e -> { msg.setText(t[k]); msg.setForeground(c[k]); });
            g.add(b); p.add(b);
        }

        f.add(msg);
        f.add(p, "South");
        f.setSize(500, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}

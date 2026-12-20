import javax.swing.*;
import java.awt.*;

public class mycalculator extends JFrame {
    TextField[] tf = new TextField[3];

    mycalculator() {
        String[] lbl = {"Number 1: ", "Number 2: ", "Result: "};
        int[] y = {100, 170, 320};
        for (int i = 0; i < 3; i++) {
            Label l = new Label(lbl[i]); l.setBounds(50, y[i], 100, 30);
            (tf[i] = new TextField()).setBounds(160, y[i], 100, 30);
            add(l); add(tf[i]);
        }

        String[] ops = {"+", "-", "*", "/"};
        for (int i = 0; i < 4; i++) {
            Button b = new Button(ops[i]);
            b.setBounds(50 + i * 70, 250, 40, 40);
            b.addActionListener(e -> {
                double n1 = Double.parseDouble(tf[0].getText()),
                n2 = Double.parseDouble(tf[1].getText());
                tf[2].setText("" + switch (e.getActionCommand()) {
                    case "+" -> n1 + n2;
                    case "-" -> n1 - n2;
                    case "*" -> n1 * n2;
                    default  -> n1 / n2;
                });
            });
            add(b);
        }

        setSize(400, 500); 
        setLayout(null); 
        setTitle("Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE); setVisible(true);
    }

    public static void main(String[] args) { new mycalculator(); }
}
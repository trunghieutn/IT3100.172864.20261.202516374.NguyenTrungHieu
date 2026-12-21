
package hust.soict.computerengineering.swing;

import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AWTAccumulator extends Frame {

    private TextField tfInput;
    private TextField tfOutput;
    private int sum = 0;

    public AWTAccumulator() {
        setTitle("AWT Accumulator");
        setLayout(new GridLayout(2, 2));

        add(new Label("Enter an Integer:"));
        tfInput = new TextField(10);
        add(tfInput);

        add(new Label("Accumulated Sum:"));
        tfOutput = new TextField(10);
        tfOutput.setEditable(false);
        add(tfOutput);

        tfInput.addActionListener(new TFInputListener());

        setSize(350, 120);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    private class TFInputListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                int number = Integer.parseInt(tfInput.getText());
                sum += number;

                tfOutput.setText(String.valueOf(sum));
                tfInput.setText("");

            } catch (NumberFormatException ex) {
                tfInput.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new AWTAccumulator();
    }
}

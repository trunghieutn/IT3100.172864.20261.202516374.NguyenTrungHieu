
package hust.soict.computerengineering.swing;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class NumberGrid extends JFrame {

    private JTextField tfDisplay;
    private JButton[] btnNumbers = new JButton[10];
    private JButton btnDelete;
    private JButton btnReset;

    public NumberGrid() {
        setTitle("Number Grid");
        setLayout(new BorderLayout());

        tfDisplay = new JTextField();
        tfDisplay.setEditable(false);
        tfDisplay.setComponentOrientation(
                ComponentOrientation.RIGHT_TO_LEFT
        );

        add(tfDisplay, BorderLayout.NORTH);

        JPanel panelButtons = new JPanel();
        panelButtons.setLayout(new GridLayout(4, 3, 2, 2));

        ButtonListener listener = new ButtonListener();

        for (int i = 1; i <= 9; i++) {
            btnNumbers[i] = new JButton(String.valueOf(i));
            btnNumbers[i].addActionListener(listener);
            panelButtons.add(btnNumbers[i]);
        }

        btnDelete = new JButton("DEL");
        btnDelete.addActionListener(listener);
        panelButtons.add(btnDelete);

        btnNumbers[0] = new JButton("0");
        btnNumbers[0].addActionListener(listener);
        panelButtons.add(btnNumbers[0]);

        btnReset = new JButton("C");
        btnReset.addActionListener(listener);
        panelButtons.add(btnReset);

        add(panelButtons, BorderLayout.CENTER);

        setSize(300, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private class ButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {

            String button = e.getActionCommand();
            String currentText = tfDisplay.getText();

            if (button.equals("C")) {
                tfDisplay.setText("");
            }

            else if (button.equals("DEL")) {
                if (!currentText.isEmpty()) {
                    tfDisplay.setText(
                            currentText.substring(
                                    0, currentText.length() - 1
                            )
                    );
                }
            }

            else {
                tfDisplay.setText(currentText + button);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NumberGrid());
    }
}

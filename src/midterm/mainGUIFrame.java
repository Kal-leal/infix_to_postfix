package midterm;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class mainGUIFrame extends JFrame implements ActionListener{
    private TitledBorder nameLine;
    private JPanel mainPanel;
    private JLabel infixLabel, postfixLabel;
    private JTextField infixText, postfixText;
    private JRadioButton convert1, evaluate1;

    public mainGUIFrame() {
        mainPanel = new JPanel();
        nameLine = BorderFactory.createTitledBorder("Infix to Postfix");
        nameLine.setTitleJustification(TitledBorder.CENTER);
        mainPanel.setBorder(nameLine);

        infixLabel = new JLabel("Infix Expression:");
        infixLabel.setBounds(50, 80, 150, 25);
        infixText = new JTextField();
        infixText.setBounds(175, 80, 165, 25);

        convert1 = new JRadioButton("Infix to Postfix");
        convert1.setBounds(65, 150, 100, 25);
        evaluate1 = new JRadioButton("Evaluate Postfix");
        evaluate1.setBounds(85, 150, 100, 25);

        postfixLabel = new JLabel("Postfix Expression:");
        postfixLabel.setBounds(50, 180, 150, 25);
        postfixText = new JTextField();
        postfixText.setBounds(175, 180, 165, 25);

        mainPanel.add(infixLabel);
        mainPanel.add(infixText);
        mainPanel.add(convert1);
        mainPanel.add(evaluate1);
        mainPanel.add(postfixLabel);
        mainPanel.add(postfixText);
        mainPanel.add(new JLabel());

        setTitle("Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setBounds(300, 250, 400, 300);
        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}

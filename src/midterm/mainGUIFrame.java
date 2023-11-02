package midterm;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import midterm.MyStack.StackUnderflowException;
import midterm.OperatorPrecedence.InfixToPostfix;
import midterm.OperatorPrecedence.StackException;

public class mainGUIFrame extends JFrame implements ActionListener{
    private TitledBorder nameLine;
    private JPanel mainPanel;
    private JLabel infixLabel, postfixLabel;
    private JTextField infixText, postfixText;
    private JRadioButton convert1, evaluate1;

    public mainGUIFrame() {
        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        nameLine = BorderFactory.createTitledBorder("Infix to Postfix");
        nameLine.setTitleJustification(TitledBorder.CENTER);
        mainPanel.setBorder(nameLine);

        infixLabel = new JLabel("Infix Expression:");
        infixLabel.setBounds(50, 80, 150, 25);
        infixText = new JTextField();
        infixText.setBounds(175, 80, 165, 25);

        convert1 = new JRadioButton("Infix to Postfix");
        convert1.setBounds(50, 130, 150, 25);
        convert1.addActionListener(this::actionPerformed);
        evaluate1 = new JRadioButton("Evaluate Postfix");
        evaluate1.setBounds(197, 130, 150, 25);

        postfixLabel = new JLabel("Postfix Expression:");
        postfixLabel.setBounds(50, 200, 150, 25);
        postfixText = new JTextField();
        postfixText.setBounds(175, 200, 165, 25);


        mainPanel.add(infixLabel);
        mainPanel.add(infixText);
        mainPanel.add(convert1);
        mainPanel.add(evaluate1);
        mainPanel.add(postfixLabel);
        mainPanel.add(postfixText);
        mainPanel.add(new JLabel());

        setTitle("Expression Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        setBounds(200, 200, 400, 300);
        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == convert1) {
            String enterInfix = infixText.getText();

            try{
                String postfixEx = InfixToPostfix.toPostfix(enterInfix);
                postfixText.setText(postfixEx);
            } catch (StackUnderflowException ex) {
                JOptionPane.showMessageDialog(this, "ERROR: CANNOT BE CONVERTED.", "Error", JOptionPane.ERROR_MESSAGE);

            }
        }
    }


    public static void main(String[] args) {
        mainGUIFrame hello = new mainGUIFrame();
        hello.setVisible(true);
    }
}

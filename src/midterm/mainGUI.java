package midterm;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import midterm.MyStack.StackUnderflowException;
import midterm.OperatorPrecedence.StackException;
import midterm.OperatorPrecedence.InfixToPostfix;
import midterm.OperatorPrecedence.PostfixEval;
public class mainGUI extends JFrame implements ActionListener{
    private TitledBorder boarderLine;
    private JPanel mainPanel;
    private JLabel infixLabel, postfixLabel;
    private JTextField infixText, postfixText;
    private JButton convertToPostfix;
    private TitledBorder evalBorder;
    private JTextArea displayPostfixEval;
    private JScrollPane textScroll;
    private PostfixEval displayText;

    public mainGUI() {
        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        boarderLine = new TitledBorder(BorderFactory.createTitledBorder("Infix to Postfix"));
        boarderLine.setTitleJustification(TitledBorder.CENTER);
        mainPanel.setBorder(boarderLine);

        infixLabel = new JLabel("Infix Expression:");
        infixLabel.setBounds(120, 30, 150, 35);
        infixText = new JTextField();
        infixText.setBounds(120, 60, 150, 35);

        convertToPostfix = new JButton("Infix to Postfix");
        convertToPostfix.setBounds(315, 55, 120, 23);
        convertToPostfix.addActionListener(this);

        postfixLabel = new JLabel("Postfix Expression:");
        postfixLabel.setBounds(483, 30, 250, 35);
        postfixText = new JTextField();
        postfixText.setBounds(483, 60, 150, 35);

        evalBorder = BorderFactory.createTitledBorder("Postfix Evaluation");
        evalBorder.setTitleJustification(TitledBorder.LEFT);

        displayPostfixEval = new JTextArea(20, 40);
        textScroll = new JScrollPane(displayPostfixEval);
        textScroll.setBounds(50, 140, 690, 300);

        textScroll.setBorder(evalBorder);

        mainPanel.add(infixLabel);
        mainPanel.add(infixText);
        mainPanel.add(convertToPostfix);
        mainPanel.add(postfixLabel);
        mainPanel.add(postfixText);
        mainPanel.add(textScroll);
        mainPanel.add(new JLabel());

        displayText = new PostfixEval(displayPostfixEval);

        setTitle("Expression Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setBounds(200, 200, 800, 600);
        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() != convertToPostfix) {
            return;
        }

        String enterInfixExpression = infixText.getText();
        try {
            String postfixEx = InfixToPostfix.toPostfix(enterInfixExpression);
            postfixText.setText(postfixEx);

            displayText.evaluate(postfixEx);
            displayPostfixEval.setText(displayText.getPostfixTable());
        } catch (StackUnderflowException | StackException | NumberFormatException exception) {
            String errorMessage = (exception instanceof NumberFormatException) ?
                    "Error: Invalid operand in the expression." :
                    "Error: Postfix evaluation failed.";

            JOptionPane.showMessageDialog(this, errorMessage, "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            mainGUI hello = new mainGUI();
            hello.setVisible(true);
        });
    }
}

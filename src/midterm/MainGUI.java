package midterm;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import midterm.MyStack.StackUnderflowException;
import midterm.OperatorPrecedence.StackException;
import midterm.OperatorPrecedence.InfixToPostfix;
import midterm.OperatorPrecedence.PostfixEval;

/**
 * This MainGUI class represents the interface of converting infix expression
 *  to postfix expression.
 */
public class MainGUI extends JFrame implements ActionListener{
    private JTextField infixText, postfixText;
    private JButton convertToPostfix;
    private JTextArea displayPostfixEval;
    private PostfixEval displayText;

    public MainGUI() {
        buildComponents();
    }

    private void buildComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(null);
        TitledBorder boarderLine = new TitledBorder(BorderFactory.createTitledBorder("Infix to Postfix"));
        boarderLine.setTitleJustification(TitledBorder.CENTER);
        mainPanel.setBorder(boarderLine);

        JLabel infixLabel = new JLabel("Infix Expression:");
        infixLabel.setBounds(120, 30, 150, 35);
        infixText = new JTextField();
        infixText.setBounds(120, 60, 150, 35);

        convertToPostfix = new JButton("Infix to Postfix");
        convertToPostfix.setBounds(315, 55, 120, 23);
        convertToPostfix.addActionListener(this);

        JLabel postfixLabel = new JLabel("Postfix Expression:");
        postfixLabel.setBounds(483, 30, 250, 35);
        postfixText = new JTextField();
        postfixText.setBounds(483, 60, 150, 35);

        TitledBorder evalBorder = BorderFactory.createTitledBorder("Postfix Evaluation");
        evalBorder.setTitleJustification(TitledBorder.LEFT);

        displayPostfixEval = new JTextArea(20, 40);
        JScrollPane textScroll = new JScrollPane(displayPostfixEval);
        textScroll.setBounds(50, 140, 690, 300);

        textScroll.setBorder(evalBorder);

        mainPanel.add(infixLabel);
        mainPanel.add(infixText);
        mainPanel.add(convertToPostfix);
        mainPanel.add(postfixLabel);
        mainPanel.add(postfixText);
        mainPanel.add(textScroll);
        mainPanel.add(new JLabel());

//        displayText = new PostfixEval(displayPostfixEval);

        setTitle("Expression Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setBounds(200, 200, 800, 600);
        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
//        if (e.getSource() != convertToPostfix) {
//            return;
//        }
//
//        String enterInfix = infixText.getText();
//        try{
//            String convertPostfix = InfixToPostfix.toPostfix(enterInfix);
//            postfixText.setText(convertPostfix);
//
//            displayText = new PostfixEval(displayPostfixEval);
//            displayText.evaluate(convertPostfix);
//
//            String postfixEvalTable = displayText.getPostfixTable();
//            displayPostfixEval.setText(postfixEvalTable);
//        } catch (StackUnderflowException | NumberFormatException | StackException exceptions) {
//            String promptMessage;
//
//            if (exceptions instanceof NumberFormatException) {
//                promptMessage = "Error: Invalid operands.";
//            } else {
//                promptMessage = "Error: Postfix expression failed to evaluate.";
//            }
//
//            JOptionPane.showMessageDialog(this, promptMessage, "ERROR", JOptionPane.ERROR_MESSAGE );
//        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainGUI displayGUI = new MainGUI();
            displayGUI.setVisible(true);
        });
    }
}

import javax.swing.*;
import java.awt.*;

public class SimpleBank {
    private double balance;

    public void showLoginFrame() {
        JFrame loginFrame = new JFrame("Register / Login");
        loginFrame.setSize(400, 250);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);
        JLabel amountLabel = new JLabel("Initial Amount:");
        JTextField amountField = new JTextField(15);
        JButton registerBtn = new JButton("Register");

        gbc.gridx = 0; gbc.gridy = 0;
        loginFrame.add(userLabel, gbc);
        gbc.gridx = 1;
        loginFrame.add(userField, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        loginFrame.add(passLabel, gbc);
        gbc.gridx = 1;
        loginFrame.add(passField, gbc);
        gbc.gridx = 0; gbc.gridy = 2;
        loginFrame.add(amountLabel, gbc);
        gbc.gridx = 1;
        loginFrame.add(amountField, gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        loginFrame.add(registerBtn, gbc);

        registerBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            String amt = amountField.getText();
            if (!user.isEmpty() && !pass.isEmpty() && amt.matches("\\d+(\\.\\d+)?")) {
                balance = Double.parseDouble(amt);
                loginFrame.dispose();
                showBankFrame(user, pass);
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Invalid details!");
            }
        });

        loginFrame.setVisible(true);
    }

    public void showBankFrame(String user, String pass) {
        JFrame bankFrame = new JFrame("Bank Application");
        bankFrame.setSize(400, 300);
        bankFrame.setLocationRelativeTo(null);
        bankFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        bankFrame.setLayout(new GridLayout(4, 1, 10, 10));

        JButton checkBalanceBtn = new JButton("Check Balance");
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton exitBtn = new JButton("Exit");

        bankFrame.add(checkBalanceBtn);
        bankFrame.add(depositBtn);
        bankFrame.add(withdrawBtn);
        bankFrame.add(exitBtn);

        checkBalanceBtn.addActionListener(e -> JOptionPane.showMessageDialog(bankFrame, "Balance: " + balance));

        depositBtn.addActionListener(e -> {
            String amt = JOptionPane.showInputDialog(bankFrame, "Enter amount to deposit:");
            if (amt != null && amt.matches("\\d+(\\.\\d+)?")) balance += Double.parseDouble(amt);
        });

        withdrawBtn.addActionListener(e -> {
            String amt = JOptionPane.showInputDialog(bankFrame, "Enter amount to withdraw:");
            if (amt != null && amt.matches("\\d+(\\.\\d+)?")) {
                double val = Double.parseDouble(amt);
                if (val <= balance) balance -= val;
                else JOptionPane.showMessageDialog(bankFrame, "Insufficient funds!");
            }
        });

        exitBtn.addActionListener(e -> System.exit(0));

        bankFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleBank().showLoginFrame());
    }
}

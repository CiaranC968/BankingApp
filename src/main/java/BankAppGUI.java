import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankAppGUI {

    private BankAccount account;
    private JFrame frame;
    private JTextField nameField;
    private JTextField balanceField;
    private JComboBox<AccountType> typeCombo;
    private JTextField depositField;
    private JTextField withdrawField;
    private JLabel balanceLabel;





    public BankAppGUI() {
        createAccountScreen();

    }

    public void createAccountScreen(){
        frame = new JFrame("Create Bank Account");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400,250);
        frame.setLayout(new GridLayout(5,2,10,10));

        frame.add(new JLabel("Owner Name"));
        nameField = new JTextField();
        frame.add(nameField);

        frame.add(new JLabel("Starting Balance"));
        balanceField = new JTextField();
        frame.add(balanceField);

        frame.add(new JLabel("Account Type"));
        typeCombo = new JComboBox<>(AccountType.values());
        frame.add(typeCombo);

        JButton createButton = new JButton("Create Account");
        frame.add(new JLabel());
        frame.add(createButton);

        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

               try {
                   String owner = nameField.getText();
                   double balance = Double.parseDouble(balanceField.getText());
                   AccountType type = (AccountType) typeCombo.getSelectedItem();

                   account = new BankAccount(owner, balance, type);
                   creatBankOperationsScreen();

               } catch (NumberFormatException ex){
                   JOptionPane.showMessageDialog(frame,"Enter a valid balance");
               }

            }
        });
        frame.setVisible(true);

    }


    public void creatBankOperationsScreen(){
        frame.getContentPane().removeAll();
        frame.setTitle("Bank Account - " + account.getOwner());
        frame.setLayout(new GridLayout(5,2,10,10));

        depositField = new JTextField();
        withdrawField = new JTextField();
        balanceLabel = new JLabel("Balance : £" + account.getBalance());

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton  = new JButton("Withdraw");

        depositButton.addActionListener(_ -> {
            try {
                double amount = Double.parseDouble(depositField.getText());
                account.deposit(amount);
                balanceLabel.setText("Balance: £" + account.getBalance());
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(frame,"Enter a valid Number!");
            }
        });

        withdrawButton.addActionListener(_ -> {
            try{
                double amount = Double.parseDouble(withdrawField.getText());

                if (amount >= account.getBalance()){
                    JOptionPane.showMessageDialog(frame, "Not Enough Funds");
                } else {
                    account.withdraw(amount);
                    balanceLabel.setText("Balance : £" + account.getBalance());
                }


            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(frame, "Enter a Valid Number!");
            }
        });


        frame.add(new JLabel("Deposit amount:"));
        frame.add(depositField);
        frame.add(depositButton);
        frame.add(new JLabel("Withdraw amount"));
        frame.add(withdrawField);
        frame.add(withdrawButton);
        frame.add(new JLabel(""));
        frame.add(balanceLabel);

        frame.revalidate();
        frame.repaint();

    }
}




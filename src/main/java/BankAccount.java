import java.util.ArrayList;

public class BankAccount {
    private static int nextId = 1;

    private final int accountId;
    private String owner;
    private double balance;
    private AccountType type;

    private ArrayList<BankAccount> accounts = new ArrayList<>();

    public BankAccount(String owner, double balance, AccountType type) {
        this.accountId = nextId++;
        this.owner = owner;
        this.balance = balance;
        this.type = type;
    }

    public BankAccount createAccount(String owner,double balance, AccountType type){
        BankAccount account = new BankAccount(owner, balance, type);
        accounts.add(account);
        return account;
    }


    // Getters
    public int getAccountId() {
        return accountId;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    public AccountType getType() {
        return type;
    }

    // Setters
    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    // Deposit
    public void deposit(double moneyIn) {
        this.balance += moneyIn;
        System.out.println("You have deposited: £" + moneyIn +
                " | New Balance: £" + balance);
    }

    // Withdraw
    public void withdraw(double moneyOut) {
        if (moneyOut > this.balance) {
            System.out.println("You do not have enough funds!");
        } else {
            this.balance -= moneyOut;
            System.out.println("You have withdrawn: £" + moneyOut +
                    " | New Balance: £" + balance);
        }
    }
}



public class BankAccount {
    String accountNumber;
    String name;
    double saving_balance;

    void setdata(String accountNumber, String name, double saving_balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.saving_balance = saving_balance;
    }
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Name: " + name);
        System.out.println("Saving Balance: " + saving_balance);
    }
    void withdraw(double amount) {
        if (amount <= saving_balance) {
            saving_balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
    void deposit(double amount) {
        saving_balance += amount;
        System.out.println("Deposited: " + amount);
    }
    void transfer(BankAccount recipient, double amount) {
        if (amount <= saving_balance) {
            saving_balance -= amount;
            recipient.saving_balance += amount;
            System.out.println("Transferred: " + amount + " to " + recipient.name);
        } else {
            System.out.println("Insufficient balance.");
            }
        }

        public static void main(String[] args) {
            BankAccount account1 = new BankAccount();
            BankAccount account2 = new BankAccount();
            BankAccount account3 = new BankAccount();

            account1.setdata("123456","Parth", 1000.0);
            account2.setdata("234567","Radha",2000.0);
            account3.setdata("345678","Jagruti",3000.0);

            account1.display();
            account2.display(); 
            account3.display();

            account1.withdraw(200.0);
            account1.deposit(300.0);
            account1.transfer(account2, 150.0);

            account1.display();
            account2.display();
            account3.display();

        }
}
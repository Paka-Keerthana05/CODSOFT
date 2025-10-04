
import java.util.Scanner;

public class AtmApp {
   public static void main(String[] args){
    BankAcc acc=new BankAcc(4000,1234);
    ATM atm=new ATM(acc);
    atm.startATM();
   }
}
interface AtmInterface{
  void checkBalance();
  void deposit(double amount);
  void withdraw(double amount);
}
class BankAcc{
  private double balance;
  private int pin;
  public BankAcc(double balance,int pin){
    this.balance=balance;
    this.pin=pin;
  }
  public double getBalance(){
    return balance;
  }
  public boolean validatePin(int enterPin){
    return this.pin==enterPin;
  }
  public void deposit(double amt){
    balance+=amt;
  }
  public boolean withdraw(double amt){
    if(amt >balance){
      return false;
    }
    balance-=amt;
    return true;
  }
}
class ATM implements AtmInterface {
    private BankAcc account;
    private Scanner sc = new Scanner(System.in);

    public ATM(BankAcc account) {
        this.account = account;
    }

    @Override
    public void checkBalance() {
        System.out.println("Your current balance: ₹" + account.getBalance());
    }

    @Override
    public void deposit(double amount) {
        account.deposit(amount);
        System.out.println("₹" + amount + " deposited successfully!");
        checkBalance();
    }

    @Override
    public void withdraw(double amount) {
        if (account.withdraw(amount)) {
            System.out.println("Please collect your cash: ₹" + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
        checkBalance();
    }

    public void startATM() {
        System.out.print("Please Enter Your 4-digit PIN: ");
        int enterPin = sc.nextInt();

        if (!account.validatePin(enterPin)) {
            System.out.println("Incorrect PIN. Access Denied!");
            System.out.println("Please try again later");
            return;
        }

        while (true) {
            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                     System.out.println("Have a great day ahead");
                    return;
                default:
                    System.out.println("Invalid choice! Please select again.");
            }
        }
    }
}


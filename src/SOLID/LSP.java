package SOLID;
abstract class BankAccount{
    protected double balance;
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        System.out.println("Deposited: " + amount + ", New Balance: " + balance);
    }
    public double getBalance() {
        return balance;
    }
}
abstract class WithdrawableAccount extends BankAccount {
    public WithdrawableAccount(double initialBalance) {
        super(initialBalance);
    }
    public abstract void withdraw(double amount);
}

// SavingsAccount -> Withdrawable hai
class SavingsAccount extends WithdrawableAccount {
    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance in Savings Account!");
        }
        balance -= amount;
        System.out.println("Savings withdrawn: " + amount + ", Balance: " + balance);
    }
}

// CurrentAccount -> Withdrawable hai
class CurrentAccount extends WithdrawableAccount {
    private final double overdraftLimit = 10000;

    public CurrentAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > balance + overdraftLimit) {
            throw new IllegalArgumentException("Overdraft limit exceeded!");
        }
        balance -= amount;
        System.out.println("Current withdrawn: " + amount + ", Balance: " + balance);
    }
}

// FixedDepositAccount -> Sirf BankAccount extend karega (WithdrawableAccount nahi!)
class FixedDepositAccount extends BankAccount {
    private final int lockInMonths;

    public FixedDepositAccount(double initialBalance, int lockInMonths) {
        super(initialBalance);
        this.lockInMonths = lockInMonths;
    }

    // FD-specific operation
    public double calculateMaturityAmount(double interestRate) {
        return balance + (balance * interestRate * lockInMonths / 12.0);
    }
}

class AtmWithdrawalService {
    // Ab ATM sirf WithdrawableAccount hi accept karega!
    public void withdrawMoney(WithdrawableAccount account, double amount) {
        account.withdraw(amount);
    }
}
class DepositService {
    // Deposit sab accounts me chalega (Savings, Current, FD — sab!)
    public void depositMoney(BankAccount account, double amount) {
        account.deposit(amount);
    }
}
public class LSP {
}

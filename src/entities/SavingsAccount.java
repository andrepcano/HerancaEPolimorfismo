package entities;

//"final" significa que essa classe n pode ser herdada
public class SavingsAccount extends Account{

    private Double interestRate;

    public SavingsAccount() {
        super();
    }

    public SavingsAccount(Integer number, Double balance, String holder, Double interestRate) {
        super(number, balance, holder);
        this.interestRate = interestRate;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public void updateBalance() {
        balance += balance * interestRate;
    }

    @Override//sobrescrever o metodo Account
    public final void withdraw(double amount) {
        balance -= amount;
    }
}

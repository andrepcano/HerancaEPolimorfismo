package entities;

public class BussinessAccount extends Account { //extends inicia a herança

    private Double loanLimit;

    public BussinessAccount() {
        super();
    }

    public BussinessAccount(Integer number, Double balance, String holder, Double loanLimit) {
        super(number, balance, holder); //herda da classe Account
        this.loanLimit = loanLimit;
    }

    public Double getLoanLimit() {
        return loanLimit;
    }

    public void setLoanLimit(Double loanLimit) {
        this.loanLimit = loanLimit;
    }

    public void loan(double amount) {
        if (amount <= loanLimit)
                balance += amount - 10.0;
    }

    @Override
    public void withdraw(double amount) {
        super.withdraw(amount);
        balance -=  2.0;
    }
}

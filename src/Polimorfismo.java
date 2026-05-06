import entities.Account;
import entities.SavingsAccount;

public class Polimorfismo {
    public static void main(String[] args) {

        Account x = new Account(1020, 1000.0, "Maria");
        Account y = new SavingsAccount(1021, 1000.0, "Alex", 0.01);

        x.withdraw(50.0);
        y.withdraw(50.0);

        System.out.println(x.getBalance());
        System.out.println(y.getBalance());

    }
}

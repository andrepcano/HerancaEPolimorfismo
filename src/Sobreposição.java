import entities.Account;
import entities.BussinessAccount;
import entities.SavingsAccount;

public class Sobreposição {
    public static void main(String[] args) {

        Account acc1 = new Account(1001, 1000.0, "Alex");
        acc1.withdraw(200.0);
        System.out.println("Balance: " + acc1.getBalance());

        //com a sobreposição na subclasse
        Account acc2 = new SavingsAccount(1002, 1000.0, "Maria", 0.01);
        acc2.withdraw(200.0);
        System.out.println("balance: " + acc2.getBalance());

        //sobreposição usando super aproveitando a lógica da superclasse
        Account acc3 = new BussinessAccount(1003, 1000.0, "Bob", 500.0);
        acc3.withdraw(200.0);
        System.out.println("Balance: " + acc3.getBalance());
    }
}

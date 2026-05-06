import entities.Account;
import entities.BussinessAccount;
import entities.SavingsAccount;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Account acc = new Account(1001, 0.0, "Alex");
        BussinessAccount bacc = new BussinessAccount(1002, 0.0, "Maria", 500.0);

        //UPCASTING

        Account acc1 = bacc;
        Account acc2 = new BussinessAccount(1003, 0.0, "Bob", 200.0);
        Account acc3 = new SavingsAccount(1004, 0.0, "Ana", 0.01);

        //DOWNCASTING

        BussinessAccount acc4 = (BussinessAccount) acc2;
        acc4.loan(100.0);

        //nao funciona pois nao da para converter o SavingsAccount para Bacc
        //BussinessAccount acc5 = (BussinessAccount) acc3;

        if (acc3 instanceof BussinessAccount) {
            BussinessAccount acc5 = (BussinessAccount) acc3;
            System.out.println("Loan!");
        }

        if (acc3 instanceof SavingsAccount) {
            SavingsAccount acc5 = (SavingsAccount) acc3;
            acc5.updateBalance();
            System.out.println("Update!");
        }

    }
}
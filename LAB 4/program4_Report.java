package Reports;
import Transaction.Accounts;
public class Report{
    public static void generateRep(Accounts acc){
        System.out.println("Transaction Report: \n");
        System.out.println("Account number: "+acc.accno);
        System.out.println("Balance: "+acc.balance);
    }
}

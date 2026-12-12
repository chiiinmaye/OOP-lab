import Transaction.Accounts;
import Reports.Report;
public class Main{
    public static void main(String[] args){
        Accounts a1= new Accounts("AC1001",5000.00);
        a1.deposit(1000.0);
        a1.withdraw(2000.0);
        Report.generateRep(a1);
        System.out.println("Chinmaye R 1Wn25Cs055");
    }
}

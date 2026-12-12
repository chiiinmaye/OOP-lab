package Transaction;
public class Accounts{
    public String accno;
    public double balance;
    public Accounts(String accno, double balance){
        this.accno=accno;
        this.balance=balance;
    }
    public void withdraw(double amt){
        if(amt>0 && amt<=balance){
            balance-=amt;
            System.out.println("Withdrawn: Rs."+amt);
        }
    }
    public void deposit(double amt){
        if(amt>0){
            balance+=amt;
            System.out.println("Deposited: Rs."+amt);
        }
        else{System.out.println("Invalid amount");}
    }
}

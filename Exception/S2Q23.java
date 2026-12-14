import java.util.*;

class InsufficientFundsException extends Exception{
    InsufficientFundsException(String msg){
        super(msg);
    }
}
class CheckingAccount{
    double balance;

    CheckingAccount(double balance){
        this.balance=balance;
    }

    void withdraw(double amt)throws InsufficientFundsException{
        if(amt>balance){
            throw new InsufficientFundsException("Insuffiecient funds. Balance is "+balance);
        }
        balance=balance-amt;
        System.out.println("Withdraw "+amt+" remaining "+balance);
    }
}

public class S2Q23{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        CheckingAccount acc=new CheckingAccount(5000);
        System.out.println("Enter amount to withdraw:");
        double amount=sc.nextDouble();

        try{
            acc.withdraw(amount);
        }
        catch(InsufficientFundsException e){
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
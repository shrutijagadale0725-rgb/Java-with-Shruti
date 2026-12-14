import java.util.*;

class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
public class S2Q1{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter age:");
        int age=sc.nextInt();
        try{
            if(age<18){
                throw  new InvalidAgeException("Age is below 18, not eligible");
            }
            System.out.println("Eligible to vote");
        }
        catch(InvalidAgeException e){
            System.out.println("Exception: "+e.getMessage());
        }
    }
}
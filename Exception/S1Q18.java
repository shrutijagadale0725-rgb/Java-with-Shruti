import java.util.*;

public class S1Q18{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int n=sc.nextInt();
        int m=sc.nextInt();

        try{
        
            int z=n/m;
            System.out.println("Division:"+z);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        finally{
            System.out.println("Finally block executed");
        }
    }
}
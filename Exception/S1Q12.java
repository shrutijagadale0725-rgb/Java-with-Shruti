import java.util.*;

public class S1Q12{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a[]={10,20,30,40,50};
        try{
            System.out.println("Enter index:");
            int idx=sc.nextInt();
            System.out.println("Element: "+a[idx]);

            System.out.println("Enter a number:");
            String s=sc.next();
            int n=Integer.parseInt(s);
            System.out.println("Converted: "+n);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Index: "+e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Not a valid number:"+e.getMessage());
        }
    }
}
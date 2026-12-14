class NegativeNumberException extends Exception{
    NegativeNumberException(String msg){
        super(msg);
    }
}

public class S2Q20{

    static void check(int n)throws NegativeNumberException{
            if(n<0){
                throw new NegativeNumberException("Negative number:"+n);
            }   
            System.out.println("Number is OK: "+n);
    }

    public static void main(String args[]){
        try{
            System.out.println("Outer try started");

            try{
                System.out.println("Inner try started");
                int r=10/0;
            }
            catch(ArithmeticException e){
                System.out.println("Cannot divide by zero");
            }
            finally{
                System.out.println("Inner finally");
            }

            check(-5);
            System.out.println("This line is skipped");
        }
        catch(NegativeNumberException e){
            System.out.println("Outer catch: "+e.getMessage());
        }
        finally{
            System.out.println("Outer finally");
        }
    }
}
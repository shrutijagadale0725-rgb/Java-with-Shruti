public class S2Q9{
    public static void main(String args[]){
        try{
            try{
                int x=10/0;
            }
            catch(ArithmeticException e){
                System.out.println("ArithmeticException: "+e.getMessage());
            }

            try{
                String s=null;
                System.out.println(s.length());
            }
            catch(NullPointerException e){
                System.out.println("NullPointerException: "+e.getMessage());
            }

            try{
                String s="Java";
                System.out.println(s.charAt(10));
            }
            catch(StringIndexOutOfBoundsException e){
                System.out.println("StringIndexOutOfBoundsException: "+e.getMessage());
            }

            try{
                int a[]=new int[3];
                a[5]=1;
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
            }
        }
        finally{
            System.out.println("Common Finally block executed");
        }
    }
}
class MyThread extends Thread{

    public void run(){
        for(int i=1; i<=10;i++){
            System.out.println(getName()+": "+i);

            try{
                Thread.sleep(500);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}

public class S1Q4{
    public static void main(String args[]){
        MyThread t=new MyThread();
        t.start();
    }
}
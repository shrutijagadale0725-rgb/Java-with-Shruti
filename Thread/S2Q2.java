class MyThread extends Thread{
   
    MyThread(String name){
        super(name);
    }

    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(getName()+" message "+i);
        }
    }

}
public class S2Q2{
    public static void main(String arg[]){
        MyThread t1=new MyThread("Thread-A");
        MyThread t2=new MyThread("Thread-B");
        MyThread t3=new MyThread("Thread-C");
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        try{
            t1.join();
            t2.join();
            t3.join();
        }
        catch(InterruptedException e){
            System.out.println(e);
        }

        
    }
}
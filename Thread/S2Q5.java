class EvenThread extends Thread{
    EvenThread(String name){
        super(name);
    }

    public void run(){
        for(int i=2;i<=20;i++){
            System.out.println(getName()+" (priority "+getPriority()+"):"+i);
            try{
                Thread.sleep(300);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
class OddThread extends Thread{
    OddThread(String name){
        super(name);
    }
    public void run(){
        for(int i=1;i<=20;i++){
            System.out.println(getName()+" (priority "+getPriority()+"):"+i);
            try{
                Thread.sleep(300);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
public class S2Q5{
    public static void main(String args[]){
        EvenThread t1=new EvenThread("Even-Thread");
        OddThread t2=new OddThread("Odd-Thread");

        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);

         t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main thread finished");
    }
}
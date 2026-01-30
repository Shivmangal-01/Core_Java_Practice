package MultiThreading;

public class ImplementingRunnableInterface implements Runnable{
    @Override
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.println("Child thread....");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread.....");
        ImplementingRunnableInterface obj=new ImplementingRunnableInterface();
        Thread t=new Thread(obj);
        t.start();
    }
}

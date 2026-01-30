package MultiThreading;

public class JoinMethod  extends Thread{
    @Override
    public void run() {
        for (int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        JoinMethod t1=new JoinMethod();
        JoinMethod t2=new JoinMethod();
        t2.setName("ChildThread-2");
        t1.setName("ChildThread-1");
        t1.start();
        t2.start();
        try{
            t1.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }


        for (int i=10;i<=15;i++){
            System.out.println(i);
        }
        System.out.println(Thread.currentThread().getName());

    }
}

package MultiThreading;

public class StopMethod  extends Thread{
    @Override
    public void run() {
        try{
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
        }

        for (int i=1;i<=5;i++){
            System.out.println(i+ " "+Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) {
        StopMethod obj=new StopMethod();
        obj.start();
        for (int i=1;i<=3;i++){
            System.out.println("*"+" "+Thread.currentThread().getName());
        }
    }
}

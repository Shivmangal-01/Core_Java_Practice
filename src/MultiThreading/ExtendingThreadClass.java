package MultiThreading;

public class ExtendingThreadClass extends Thread {
    @Override
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Child Thread.....");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread.....");
        ExtendingThreadClass obj=new ExtendingThreadClass();
        obj.start();
    }
}

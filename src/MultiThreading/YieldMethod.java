package MultiThreading;
class Xyz extends Thread{
    public void run() {
        Thread.yield();
        for (int i=1;i<5;i++){
            System.out.println(i+" "+Thread.currentThread().getName());
        }
    }
}
class Abc extends Thread{
    @Override
    public void run() {
        for (int i=1;i<5;i++){
            System.out.println("* "+Thread.currentThread().getName());
        }
    }
}
class Pqr extends Thread{
    @Override
    public void run() {
        for (int i=1;i<5;i++){
            System.out.println("#"+" "+ Thread.currentThread().getName());
        }
    }
}
public class YieldMethod {
    public static void main(String[] args) {
        Xyz t1=new Xyz();
        t1.start();

        Abc t2=new Abc();
        t2.start();

        Pqr t3=new Pqr();
        t3.start();
    }
}


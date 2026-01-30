package MultiThreading;
class PrintingTable{
    static synchronized void printingTable(int n){
        for(int i=1;i<=5;i++){
            System.out.println(n*i);
            try{
                Thread.sleep(400);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
class ThreadOne extends Thread{
    public void run(){
        PrintingTable.printingTable(2);
    }
}
class ThreadTwo extends Thread{
    public void run(){
        PrintingTable.printingTable(10);
    }
}
public class StaticSynchronizedMethod {
    public static void main(String[] args) {
        ThreadOne t1=new ThreadOne();
        ThreadTwo t2=new ThreadTwo();
        t1.start();
        t2.start();
    }
}

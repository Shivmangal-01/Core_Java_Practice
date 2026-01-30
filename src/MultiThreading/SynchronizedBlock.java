package MultiThreading;
class AnotherTable{

    void printTable(int n){
        synchronized (this){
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

}
class Thread3 extends Thread{
    AnotherTable t;
    Thread3(AnotherTable t){
        this.t=t;
    }
    public void run(){
        t.printTable(2);
    }
}

class Thread4 extends  Thread{
    AnotherTable t;
    Thread4(AnotherTable t){
        this.t=t;
    }
    public void run(){
        t.printTable(5);
    }
}
public class SynchronizedBlock {
    public static void main(String[] args) {
        AnotherTable obj=new AnotherTable();
        Thread3 t3=new Thread3(obj);
        Thread4 t4=new Thread4(obj);
        t3.start();
        t4.start();
    }
}

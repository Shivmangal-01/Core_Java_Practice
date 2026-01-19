package inheritance;

public class HASADemo {
    void m1(){
        System.out.println("One class");
    }
}
class child{
    public static void main(String[] args) {
        HASADemo obj=new HASADemo(); //HAS-A
        obj.m1();
    }
}
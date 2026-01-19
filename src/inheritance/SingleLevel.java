package inheritance;

public class SingleLevel {
    void m1(){
        System.out.println("method in super class");
    }
}
class SingleLevelChild extends SingleLevel{
    void m2(){
        System.out.println("Method in subclass");
    }
}
class test{
    public static void main(String[] args) {
        SingleLevelChild obj=new SingleLevelChild();
        obj.m1();
        obj.m2();
    }
}

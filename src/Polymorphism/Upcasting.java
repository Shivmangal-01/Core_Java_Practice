package Polymorphism;
class UpcastParent{
    void show(){
        System.out.println("PArent");
    }
}
class UpcastChild extends UpcastParent{
    @Override
    void show() {
        System.out.println("Child");
    }
    void m1(){
        System.out.println("Child add on method");
    }

}
public class Upcasting {
    public static void main(String[] args) {
        UpcastParent up=new UpcastChild();
        up.show(); //child overriden called
        //up.m1();    //cannot call because in upcasting we can call only parent class methods and ovveriiden child class reference
    }
}

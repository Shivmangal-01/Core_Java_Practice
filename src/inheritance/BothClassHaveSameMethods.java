package inheritance;

public class BothClassHaveSameMethods{
    void show(){
        System.out.println("Method in Parent class");
    }
}
class Child extends BothClassHaveSameMethods {
//    void show(){
//        System.out.println("Method in child class");
//    }

    public static void main(String[] args) {
        Child c=new Child();
        c.show();
    }
}

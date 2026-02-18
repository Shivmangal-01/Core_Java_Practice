package Polymorphism.Overriding;
class Parent{
    Parent show(){
        System.out.println("Parent class method");
        return this;
    }
}
public class CovarientReturnType  extends Parent{
    @Override
    Parent show() {
        System.out.println("Child class method");
        return this;
    }
//    @Override
//    CovarientReturnType show(){
//        System.out.println("Child class method");
//        return this;
//    }

    public static void main(String[] args) {
        CovarientReturnType obj=new CovarientReturnType();
        obj.show();
    }
}

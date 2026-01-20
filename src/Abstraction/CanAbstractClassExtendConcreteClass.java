package Abstraction;
class ConcreteParent{
    void show(){
        System.out.println("Concrete parent method");

    }

}
abstract class Parent1 extends  ConcreteParent{
    abstract void add();

}

public class CanAbstractClassExtendConcreteClass extends Parent1 {
    @Override
    void add() {
        System.out.println("Addition method of parent abstract class" );
    }

    public static void main(String[] args) {
        CanAbstractClassExtendConcreteClass obj=new CanAbstractClassExtendConcreteClass();
        obj.add();//parent abstract method
        obj.show();//parent concrete method

    }
}

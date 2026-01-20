package Abstraction;
//Rule-4 If abstract class extends abstract class then its not mandatory for that class to provide
//implementation to super class abstract method
abstract  class Rule4PArent{
    abstract void sub();

}
abstract class Rule4Child extends  Rule4PArent{

//    @Override
//    void sub() {
//        System.out.println("abstract Parent method");
//    }

    abstract void add();

}
public class Rule4 extends Rule4Child {
    @Override
    void add() {

    }

    @Override
    void sub() {

    }
}

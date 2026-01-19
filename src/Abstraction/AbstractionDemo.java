package Abstraction;
abstract  class Game{
    Game(){
        System.out.println("Constructor in abstract class");
    }
    abstract void play();
    void m1(){
        System.out.println("Non abstract method");
    }
}
public class AbstractionDemo  extends Game{
    AbstractionDemo(){
        System.out.println("Constructor in Extended class");
    }
    @Override
    void play() {
        System.out.println("Playing cricket");
    }

    public static void main(String[] args) {
        AbstractionDemo obj=new AbstractionDemo();
        obj.play();
        obj.m1();
        //Game obj2=new Game();  //  'Game' is abstract; cannot be instantiated
    }
}

package Abstraction;
abstract class Rule2Parent{
    abstract void m1();

    public static void main(String[] args) {

        //rule-3 we cannot create instance of abstracct class
        //Rule2Parent obj=new Rule2Parent();  //'Rule2Parent' is abstract; cannot be instantiated
    }
}
public class Rule2 {
    //rule-2 Abstract method should be present in only abstract class not in concrete class
    //abstract void m1(); //Abstract method in non-abstract class
}

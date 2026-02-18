package Polymorphism.Overriding;
//if child class define same static method as in parent class then it called method hiding

class Rule4Parent{
    static  void  show(){
        System.out.println("Parent static method");
    }
}
public class Rule4 extends Rule4Parent{
    static void show(){
        System.out.println("Child static method");
    }
    public static void main(String[] args) {
        Rule4Parent.show();
        Rule4.show();

    }
}

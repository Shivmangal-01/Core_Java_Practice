package Abstraction;
//rule-5 if concrete class extends abstract class then its mandatory to implement super class method
abstract class Rule5Parent{
    abstract int sum(int a, int b);
}
public class Rule5 extends Rule5Parent {
    @Override
    int sum(int a,int b){
        return a+b;
    }

    public static void main(String[] args) {
        Rule5 obj=new Rule5();
        System.out.println(obj.sum(10,20));
    }
}


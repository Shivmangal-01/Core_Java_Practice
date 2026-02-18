package Polymorphism.Overriding;
//Rul 2 : Method signature must be same
class Rule2Parent{
    int sum(int a,int b){
        return a+b;
    }
}
public class Rule2 extends Rule2Parent {
    @Override
    int sum(int a, int b) {
        return a+b+1000;
    }

    public static void main(String[] args) {
        Rule2 obj=new Rule2();
        System.out.println("Sum is : "+obj.sum(10,10));
    }
}

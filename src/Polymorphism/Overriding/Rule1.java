package Polymorphism.Overriding;
//Rule-1 : There should be parent child relationship between classes
class Rule1Parent{
    int sum(int a,int b){
        return a+b;
    }
}
public class Rule1 extends Rule1Parent{
    @Override
    int sum(int a, int b) {
        return a+b+100;
    }

    public static void main(String[] args) {
        Rule1 obj=new Rule1();
        System.out.println(obj.sum(10,20));
    }
}

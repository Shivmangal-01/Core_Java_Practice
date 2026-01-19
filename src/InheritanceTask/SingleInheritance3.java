package InheritanceTask;
class Parent1{
    int sum(int a,int b){
        return a+b;
    }
}
class Child1 extends Parent1{
    int sum(int a,int b,int c){
        return a+b+c;
    }
}
public class SingleInheritance3 {
    public static void main(String[] args) {
        Child1 obj=new Child1();
        System.out.println(obj.sum(10,20));
        System.out.println(obj.sum(10,20,30));

    }
}

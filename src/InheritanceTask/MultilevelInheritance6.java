package InheritanceTask;
class A4{
    int sum(int a,int b){
        return a+b;
    }
}
class A5 extends A4{
    int sub(int a,int b){
        return a-b;
    }
}
class A6 extends A5{
    int mul(int a,int b){
        return a*b;
    }

}
public class MultilevelInheritance6 {
    public static void main(String[] args) {
        A6 obj=new A6();
        System.out.println(obj.sum(10,20));
        System.out.println(obj.sub(10,20));
        System.out.println(obj.mul(10,20));
    }
}

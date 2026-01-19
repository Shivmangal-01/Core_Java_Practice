package inheritance;
class ParentA {
    int sum(int a,int b){
        return a+b;
    }
}
class ParentB extends ParentA{
    int sub(int a,int b){
        return a-b;
    }
}
class ParentC extends ParentB{
    int multiply(int a,int b){
        return a*b;
    }
}
class Child1 extends ParentC{
    int divide(int a,int b){
        return a/b;
    }
}
class Child2 extends ParentC{
    int modulus(int a, int b){
        return a%b;
    }
}
public class HybridInheritance {
    public static void main(String[] args) {
        Child2 obj=new Child2();
        System.out.println("Sum : "+obj.sum(10,20));
        System.out.println("Sub : "+obj.sub(20,10));
        System.out.println("Multiply : "+obj.multiply(10,5));
        //System.out.println("Division : "+obj.divide());  //C.E. Cannot resolve method 'divide' in 'Child2' bcoz we are not extending child1
        System.out.println("Modulus : "+obj.modulus(8,3));
    }
}

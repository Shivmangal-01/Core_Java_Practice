package InheritanceTask;
class HybridParentA {
    int sum(int a,int b){
        return a+b;
    }
}
class ParentB extends HybridParentA {
    int sub(int a,int b){
        return a-b;
    }
}
class ParentC extends ParentB {
    int multiply(int a,int b){
        return a*b;
    }
}
class HybridChild1 extends ParentC {
    int divide(int a,int b){
        return a/b;
    }
}
class HybridChild2 extends ParentC {
    int modulus(int a, int b){
        return a%b;
    }
}
public class Hybrid4 {
    public static void main(String[] args) {
        HybridChild2 obj=new HybridChild2();
        System.out.println("Sum : "+obj.sum(10,20));
        System.out.println("Sub : "+obj.sub(20,10));
        System.out.println("Multiply : "+obj.multiply(10,5));
        //System.out.println("Division : "+obj.divide());  //C.E. Cannot resolve method 'divide' in 'Child2' bcoz we are not extending child1
        System.out.println("Modulus : "+obj.modulus(8,3));
    }
}

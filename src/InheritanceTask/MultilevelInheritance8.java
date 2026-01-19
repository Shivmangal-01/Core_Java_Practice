package InheritanceTask;
class GrandParent9{
    float modulus(int a,int b){
        return a%b;
    }
}
class Parent8 extends GrandParent9{

}
public class MultilevelInheritance8 extends Parent8{
    int divide(int a,int b){
        return a/b;
    }
    public static void main(String[] args) {
        MultilevelInheritance8 obj=new MultilevelInheritance8();
        System.out.println(obj.divide(10,5));
        System.out.println(obj.modulus(12,5));
    }
}

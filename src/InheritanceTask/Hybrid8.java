package InheritanceTask;
class Hybrid8Parent{
    int sum(int a,int b,int c){
      return a+b+c;
    }
}
class Hybrid8Child extends Hybrid8Parent{
    int sub(int a,int b,int c){
        return a-b-c;
    }
}
class Hybrid8GrandChild extends Hybrid8Child{
    int mul(int a,int b,int c){
        return a*b*c;
    }
}
class Hybrid8GrandChild2 extends Hybrid8Child{

}
public class Hybrid8 {
    public static void main(String[] args) {
        Hybrid8GrandChild obj=new Hybrid8GrandChild();
        System.out.println(obj.sum(1,2,3));
        System.out.println(obj.sub(10,5,2));
        System.out.println(obj.mul(1,2,3));
        Hybrid8GrandChild2 obj2=new Hybrid8GrandChild2();
        System.out.println(obj2.sum(10,20,30));
        System.out.println(obj2.sub(100,200,60));
    }
}

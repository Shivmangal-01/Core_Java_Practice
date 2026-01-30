package Constructor;
class ParentA{
    ParentA(){
        System.out.println("ParentA default constructor ");
    }
}
class ChildA extends ParentA{
    ChildA(int i){
        System.out.println("ChildA constructor");
    }
}
class ChildB extends  ParentA{
    ChildB(String s){
        System.out.println("ChildB constructor");
    }
}
public class ConstructorInHierarchicalInheritance {
    public static void main(String[] args) {
        ChildA obj1=new ChildA(100);
        ChildB obj2=new ChildB("Java");
    }
}

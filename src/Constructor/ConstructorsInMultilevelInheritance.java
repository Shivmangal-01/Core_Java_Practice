package Constructor;
class A{
    A(){
        System.out.println("Default constructor in class A");
    }
}
class B extends A{
    B(){
        System.out.println("Default constructor in class B");
    }
}
public class ConstructorsInMultilevelInheritance extends B{
    ConstructorsInMultilevelInheritance(){
        System.out.println("Default constructor in child class");
    }
    public static void main(String[] args) {
        ConstructorsInMultilevelInheritance obj=new ConstructorsInMultilevelInheritance();
    }

}

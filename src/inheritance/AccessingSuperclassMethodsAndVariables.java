package inheritance;

public class AccessingSuperclassMethodsAndVariables {
    int x=100;
    void show(){
        System.out.println("Parent class method");
    }
}
class ChildClass extends AccessingSuperclassMethodsAndVariables{
    int x=50;
    void display(){
        System.out.println("child x: "+x);
        //using super we can access parent class variable
        System.out.println("Parent x: "+super.x);
    }
    void show(){
        //parent class method
        super.show();
        System.out.println("Child class method");

    }

    public static void main(String[] args) {
        ChildClass obj=new ChildClass();
        obj.show();
        obj.display();
    }
}

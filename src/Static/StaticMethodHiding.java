package Static;
class StaticParent{
    static  void show(){
        System.out.println("Parent show");
    }
}
public class StaticMethodHiding  extends StaticParent{
    static void show(){
        System.out.println("Child show");
    }

    public static void main(String[] args) {
      StaticParent obj=new StaticMethodHiding();
      StaticMethodHiding obj2=(StaticMethodHiding)obj;
      obj2.show();
    }
}

package Abstraction;
abstract class WayOfEating{
    abstract  void eat();
}
public class AbstractClassIndianWayOfEating  extends WayOfEating{
    @Override
    void eat() {
        System.out.println("Indian people use their hands while eating...");
    }
}

class WesterWayOfEating extends WayOfEating{
    @Override
    void eat() {
        System.out.println("Western people use fork or spoon while eating...");
    }
}
class Test{
    public static void main(String[] args) {
        WesterWayOfEating obj=new WesterWayOfEating();
        obj.eat();
        AbstractClassIndianWayOfEating obj2=new AbstractClassIndianWayOfEating();
        obj2.eat();
    }
}

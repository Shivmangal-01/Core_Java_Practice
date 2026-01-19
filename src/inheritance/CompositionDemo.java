package inheritance;
class Heart{
    void beat(){
        System.out.println("Heart is beating...");
    }
}
class Human{
    private  Heart heart;
    Human(){
        heart=new Heart();  //object created inside human

    }
    void live(){
        heart.beat();
        System.out.println("Human is alive...");
    }
}
public class CompositionDemo {
    public static void main(String[] args) {
        Human human=new Human();
        human.live();
    }
}

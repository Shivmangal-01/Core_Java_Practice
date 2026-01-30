package Constructor;
class AA{
    AA(){
        System.out.println("default constructor in AA");
    }
}
class BB extends AA{
    BB(){
        System.out.println("Default constructor in class BB");
    }
    BB(String great){
        System.out.println(great);
    }
}
public class MultilevelInheritanceConstructor extends BB{
    public static void main(String[] args) {
        BB bb=new BB("Good morning...");
    }
}

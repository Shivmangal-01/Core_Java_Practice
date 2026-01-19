package Constructor;
class PArentClass{
    PArentClass(){
        this(10);
        System.out.println("PArent - default constructor");
    }
    PArentClass(int i){
        System.out.println("PArent - one argument constructor");
    }
}
public class ConstructorChainingUsingSuper extends PArentClass {
    ConstructorChainingUsingSuper(){
        System.out.println("Child - default constructor");
    }
    ConstructorChainingUsingSuper(int i){
        this();
        System.out.println("Child - one argument constructor");
    }

    public static void main(String[] args) {
        ConstructorChainingUsingSuper obj=new ConstructorChainingUsingSuper(10);

    }

}

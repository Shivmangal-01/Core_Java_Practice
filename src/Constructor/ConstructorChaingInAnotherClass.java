package Constructor;
class PArent{
    PArent(){
        System.out.println("Default constructor - parent class");
    }
}
public class ConstructorChaingInAnotherClass extends PArent {
    ConstructorChaingInAnotherClass(int a){
        //it automatically calls parent class default constructor
        System.out.println("One argument constructor-child class");
    }

    public static void main(String[] args) {
        ConstructorChaingInAnotherClass obj=new ConstructorChaingInAnotherClass(10);

    }
}

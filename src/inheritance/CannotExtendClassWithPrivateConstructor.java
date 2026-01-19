package inheritance;

public class CannotExtendClassWithPrivateConstructor {
    private CannotExtendClassWithPrivateConstructor(){
        System.out.println("PArent class constructor");
    }
}
//class B extends CannotExtendClassWithPrivateConstructor{
//    public static void main(String[] args) {
//
//    }
//}

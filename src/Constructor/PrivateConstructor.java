package Constructor;

public class PrivateConstructor {
    private PrivateConstructor(){
        System.out.println("Private constructor");
    }

    public static void main(String[] args) {
        PrivateConstructor obj=new PrivateConstructor();

    }
}

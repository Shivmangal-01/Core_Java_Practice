package Constructor;

public class ConstructorWithArrayOfObjects {
    ConstructorWithArrayOfObjects(){
        System.out.println("Hello java");
    }

    public static void main(String[] args) {
        ConstructorWithArrayOfObjects [] arr=new ConstructorWithArrayOfObjects[3];
        for(int i=0;i< arr.length;i++){
            arr[i]=new ConstructorWithArrayOfObjects();
        }
    }
}

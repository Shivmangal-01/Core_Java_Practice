package ArrayTask;

public class AverageOfArrayElements {
    public static void main(String[] args) {
        int []array={38,67,94,90,12};
        float sum=0;
        for(int i=0;i<array.length;i++){
            sum+=array[i];
        }
        System.out.println("Average : "+(sum)/array.length);
    }
}

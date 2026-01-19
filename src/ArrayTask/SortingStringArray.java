package ArrayTask;

public class SortingStringArray {
    public static void main(String[] args) {
        String []stringArray={"Java","Python","HTML","CSS"};
        for(int i=0;i<stringArray.length;i++){
            for (int j=0;j<stringArray.length-i-1;j++){
                if(stringArray[j].compareTo(stringArray[j+1])>0){
                    String temp=stringArray[j];
                    stringArray[j]=stringArray[j+1];
                    stringArray[j+1]=temp;
                }
            }
        }
        for(String k:stringArray){
            System.out.print(k+" ");
        }
    }
}

import java.util.*;
public class Ques4 {
    public static void main(String args[]){
      Scanner s = new Scanner(System.in);
      System.out.println("Enter the size of array : ");
      int size = s.nextInt();
      System.out.println("Enter the elements of array : ");
      int numbers[] = new int[size];
      for(int i = 0 ; i < size ; i++){
        numbers[i] = s.nextInt();
      }
      int max = numbers[0]; 
      int min = numbers[0];
      for(int i = 0 ; i < size ; i++){
       if(numbers[i]>max){
            max = numbers[i];
       }
       if(numbers[i] < max){
            min = numbers[i];
       }
      }
            System.out.println("The maximum element of array : "+max);
            System.out.println("The minimum element of array : "+min);

      s.close();
    }
    
}

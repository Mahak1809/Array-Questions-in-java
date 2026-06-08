
import java.util.*;

public class Arr2 {
  public static void main(String args[]){
     System.out.println("Enter the size of Array : ");
    Scanner s = new Scanner(System.in);
     int size  = s.nextInt();
    
     int a[] = new int[size];
      System.out.println("Enter the elements of array : ");
     for(int i = 0;i < size ; i++){
        a[i] = s.nextInt();
     }
     System.out.println("The array is : ");
      for(int i = 0;i < size ; i++){
        System.out.print(a[i]+ " ");
     }   
     
  }   
}
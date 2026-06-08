import java.util.Scanner;
public class Ques5 {
     public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of array :  ");
        int size = s.nextInt();
        System.out.println("Enter the elements of array : ");
        int arr[] = new int[size];

        for( int i = 0; i < size ; i++){
            arr[i] = s.nextInt();
        }
         System.out.println("The array is : ");
          for(int i = 0; i < size ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("Even numbers are : ");
        for(int i = 0;i<size;i++){
            if(arr[i]%2==0){
                System.out.println(arr[i]);
            }
        }
        s.close();
     }
}

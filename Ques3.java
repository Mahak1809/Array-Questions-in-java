import java.util.*;
public class Ques3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of array of interger : ");
        int size = s.nextInt();
        System.out.println("Enter the integer numbers : ");
        int arr[] = new int[size];
        for(int i = 0 ;i<size;i++){
            arr[i] = s.nextInt();
        }
        int sum = 0;
        for(int i = 0;i<size;i++){
           sum += arr[i];
        }
        System.out.println("The sum of all integers is : "+sum);
        s.close();
    }
}

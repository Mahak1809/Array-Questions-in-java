import java.util.Scanner;
public class Ques7 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array : ");
        int size = s.nextInt();
        System.out.println("Enter the elements of the array : ");
        int a[] = new int[size];
        for(int i = 0;i<a.length;i++){
            a[i] = s.nextInt();
        }
        System.out.println("The Array is : ");
          for(int i = 0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        System.out.println("Enter the value you want to search : ");
        int value = s.nextInt();
        String found = "Value Found";
        String notFound = "Value Not Found";
        for(int i = 0 ; i < a.length ;i++){
            if(value==a[i]){
              System.out.println(found);
              break;
            } 
            if(value!=a[i]) {
                System.out.println(notFound);
            }
        }
        

    }   
}

import java.util.Scanner;
public class Student1 {
    public static void main(String[] args) {
      Scanner s = new Scanner(System.in);
      System.out.println("Enter the number of students : ");
      int size = s.nextInt();
      System.out.println("Enter the total marks of per student : ");
      int marks[] = new  int[size];
      for(int i = 0;i<size;i++){
          marks[i] = s.nextInt();
      }
      
      int sum = 0 ;
      for(int i = 0;i<size;i++){
        sum+=marks[i];
      }
      int average = sum/size;
      System.out.println("The Average of total marks of students is : "+average);
    }
}

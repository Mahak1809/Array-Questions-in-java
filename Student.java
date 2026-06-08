import java.util.*;
public class Student {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number of students : ");
        int students = s.nextInt();
        int marks[] = new int[students];
        System.out.println("Enter the Marks of Students : ");
        for(int i = 0; i < students; i++) {
            marks[i] = s.nextInt();
        }
        System.out.println("Marks are : ");
        for(int i = 0; i < students; i++) {
            System.out.println(marks[i]);
        }
         int sum = 0;
         for(int i = 0; i < students; i++) {
           sum += marks[i];
         }
        double average =  sum / students;
        System.out.println("The Average of marks are : "+average);
        s.close();
    }
}
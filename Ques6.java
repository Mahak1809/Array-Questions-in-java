import java.util.Scanner;
public class Ques6 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int rows = s.nextInt();
         int cols ;
        int a[][] = new int[rows][];
        for(int i= 0;i < rows;i++){
          System.out.println("Enter the column for row : ");
          cols = s.nextInt();
          a[i] = new int[cols];
          }
         
         for(int i= 0;i < a.length;i++){
            for(int j = 0 ; j < a[i].length;j++){
          System.out.println("Enter row and columns : ");  
          a[i][j] = s.nextInt();
          }
        } 

        System.out.println("The Jagged Array are : ");
         for(int i= 0;i < a.length;i++){
            for(int j = 0 ; j < a[i].length;j++){
          System.out.print(a[i][j]+" ");  
          }
          System.out.println();
        }
       
      s.close();
    }
}

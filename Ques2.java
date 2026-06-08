import java.util.Scanner;
public class Ques2 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the names of 5 user : ");
        // int size = s.nextInt();

        String name[] = new String[5];
       for(int i = 0 ; i < 5 ; i++){
            name[i] = s.next();
        }
        System.out.println("The names are following : ");
        for(int i = 0 ; i < 5 ; i++){
            System.out.println(name[i]);
        }
        System.out.println("Enter the name you want to search : ");
        String findName = s.next();
        boolean search = false;
        int i ;
        for( i = 0; i < 5 ; i++){
            if(name[i].equals(findName)){
                search = true;
               System.out.println("Name found at index : "+(i+1));
             }
            }
            if(!search){
            System.out.println("Name not found try again");
            }
               s.close();
        }
        
     
    }



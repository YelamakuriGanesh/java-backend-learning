import java.util.Scanner;

public class Reverse{
    public static void main(String[] args){
    
        Scanner scn= new Scanner(System.in);  // to direactly take the input from the User
        System.out.print("Enter a String: ");
        String st=scn.nextLine();

        String rev="";

        for(int i= st.length()-1;i>=0;i--){

            rev += st.charAt(i);
          //  System.out.println(rev);f
          
        }
        System.out.println("the Reverse of the given String: " + rev);




    }
}
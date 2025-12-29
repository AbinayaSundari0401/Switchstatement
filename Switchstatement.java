import java.util.Scanner;

public class Switchstatement 
{
    /*Given a number a, you have to use a switch 
    statement to print "One" if the given number is equal to 1, 
    "Two" if the number is 2, and so on till 9 ("Nine") else print "Unknown".

     Note: Print the statements without quotes.*/
     public static void main(String[] args){
        solve();
     }
     public static void solve() {
        // code here
        Scanner in=new Scanner(System.in);
        int a=in.nextInt();
        switch(a){
            case 1:
                System.out.print("One");
                break;
            case 2:
                System.out.print("Two");
                break;
            case 3:
                System.out.print("Three");
                break;
            case 4:
                System.out.print("Four");
                break;
            case 5:
                System.out.print("Five");
                break;
            case 6:
                System.out.print("Six");
                break;
            case 7:
                System.out.print("Seven");
                break;
            case 8:
                System.out.print("Eight");
                break;
            case 9:
                System.out.print("Nine");
                break;
            default:
               System.out.print("Unknown");
            
        }
     }
    
}

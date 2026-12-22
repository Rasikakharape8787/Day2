
import java.util.Scanner;

public class String_Operations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string:");
        String str = sc.nextLine();

        System.out.println("The string is: " + str);

        System.out.println("The length of the string is: " + str.length());

        System.out.println("The string in uppercase is: " + str.toUpperCase());

        System.out.println("The string in lowercase is: " + str.toLowerCase());

        String capitalized =str.substring(0,1).toUpperCase() +str.substring(1).toLowerCase();
        System.out.println("The string with first letter capitalized is: " + capitalized);


        System.out.println(str.replace("a", "i"));

        sc.close();
    }
}

    

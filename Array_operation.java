import java.util.Scanner;
public class Array_operation {
     public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size= sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("The elements of the array are:");
        for(int i=0;i<size;i++){
           System.out.print(arr[i]+" ");
        }
        int sum=0;
        for(int i=0;i<size;i++){
           sum +=arr[i];
        }
        System.out.println("\nThe sum of the elements of the array is: " + sum);
        double average=0;
        average=sum/size;
        System.out.println("The average of the elements of the array is: " + average);
        sc.close();
    }
    
}

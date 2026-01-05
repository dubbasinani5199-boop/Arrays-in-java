import java.util.*;
public class InsertArray {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n=sc.nextInt();
        int arr[]=new int[n+1];

        System.out.println("Enter elements: ");

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter position: ");
        int pos=sc.nextInt();

        System.out.println("Enter element: ");
        int element=sc.nextInt();

        for(int i=n;i>pos;i--){
            arr[i]=arr[i-1];
        }

        arr[pos]=element;
        n++;

        System.out.println("The output is: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+"  ");
        }
        sc.close();
        

    }
}
import java.util.*;
public class MergeArrays {
    public static void main(String args[]){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter first array size: ");
        int n=sc.nextInt();
        System.out.println("Enter second array size: ");
        int m=sc.nextInt();
        int arr1[]=new int[n];
        int arr2[]=new int[m];

        System.out.println("Enter first array elements: ");
        for(int i=0;i<n;i++){
            arr1[i]=sc.nextInt();
        }

        System.out.println("Enter Second array elements: ");
        for(int i=0;i<m;i++){
            arr2[i]=sc.nextInt();
        }

        int merged_array[]=new int[n+m];
        for(int i=0;i<n;i++){
            merged_array[i]=arr1[i];
        }
        for(int i=0;i<m;i++){
            merged_array[i+n]=arr2[i];
        }
        System.out.println("The final merged array: ");
        for(int i=0;i<n+m;i++){
           System.out.print( merged_array[i]+"  ");
        }

        sc.close();
    }
}

import java.util.*;
public class LinearSearch {
    public static void main(String atrgs[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the array size: ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.println("Enter the elements: ");

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        System.out.println("Enter the element to search: ");
        int element=sc.nextInt();
        
        int index=-1;

        for(int i=0;i<n;i++){
            if(arr[i]==element){
                index=i;
                break;
            }
        }

        if(index!=-1){
            System.out.println("Element exist in the array at "+index);
        }else{
            System.out.println("Element not exist in the array");
        }
        sc.close();
    }
}
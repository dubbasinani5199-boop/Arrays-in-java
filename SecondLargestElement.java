import java.util.*;
public class SecondLargestElement {
    public static void main(String args[]){
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the array size: ");
          int n=sc.nextInt();
          int arr[]=new int[n];

          System.out.println("Enter the elements");
          for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
          }
          int max=Integer.MIN_VALUE;
          int secondLargest=Integer.MIN_VALUE;
          
          for(int i=0;i<n;i++){
            if(max<=arr[i]){
                secondLargest=max;
                max=arr[i];
            }else if(secondLargest<=arr[i] && arr[i]!=max){
                secondLargest=arr[i];
            }
        } 
        System.out.println("The second largest element is : "+secondLargest);
          sc.close();
    }
}

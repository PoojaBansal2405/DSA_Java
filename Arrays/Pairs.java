import java.util.*;
public class Pairs{
    public static void Pairs(int[] arr){
        for(int i = 0 ; i<arr.length ; i++){
            int curr=arr[i];
            for(int j = i+1 ; j < arr.length ; j++){
               System.out.print("(" +curr + "," +arr[j] + ")");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
         Scanner scn = new Scanner(System.in);

        int n = scn.nextInt();
        
        int arr[] = new int[n];
        for(int i = 0 ; i < arr.length ; i++){
               arr[i] = scn.nextInt();
        }
       
      Pairs(arr);
       
    }
}
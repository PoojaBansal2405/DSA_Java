import java.util.*;

public class Largest{
    public static int Largest(int[] arr){
       int largest = Integer.MIN_VALUE;
        for(int i = 0 ; i< arr.length; i++){
           if(arr[i] > largest){
            largest = arr[i];
           }
        }
        return largest;
    }
    
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);

        int n = scn.nextInt();
        
        int arr[] = new int[n];
        for(int i = 0 ; i < arr.length ; i++){
               arr[i] = scn.nextInt();
        }
       
        System.out.println(Largest(arr));
       
    }
    }

public class Reverse{
    public static int Search(int arr[] , int key){
       
        int start = 0;
        int end= arr.length - 1;
         int mid = (start+end) /2;
         while(start<end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
         }

        }
    }
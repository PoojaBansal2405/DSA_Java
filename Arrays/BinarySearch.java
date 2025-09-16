public class BinarySearch{
    public static int Search(int arr[] , int key){
       
        int start = 0;
        int end= arr.length - 1;
         int mid = (start+end) /2;
         while(start<=end){
            if(arr[mid] == key ){
                return i;
            }else if(arr[mid] < key){
               start = mid + 1;
            }else if(arr[mid] > key){
                end = mid - 1;
            }
           
         }
         return -1;
    }
}
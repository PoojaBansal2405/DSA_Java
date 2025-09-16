public class 1repeat{
    public static void main(String args[]){
        Scanner scn = new Scanner(System.in);
        int[] arr = new int[n];
        boolean Repeat = false;
        for(int  i = 0 ; i < n ; i++){
            for(int j = i +1 ; j < n ; j++ ){
                if(arr[i] == arr[j]){
                 return true;
                }
            }
        }
        return false;
    }
}
public class ThreeSum{
    public static void ThreeSum(int[] arr , int target){
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i+1 ; j < arr.length ; j++){
                for(int k = j + 1 ; k < arr.length ; k++){
                    if(arr[i] + arr[j] + arr[k] == target){
                        System.out.print(arr[i]+ " ");
                        System.out.print(arr[j] + " " );
                        System.out.print(arr[k] + " ");
                         System.out.println();
                    }
                
                    
                }
            }
        }
    }
}





public static void ThreeSum(int[] arr , int target){
     Arrays.sort(arr);
     for(int i = 0 ; i < arr.length  ; i++)
         int num = arr[i];
         int left = 0;
         int right = arr.length - 1;
         
     }
 }
            
        
    
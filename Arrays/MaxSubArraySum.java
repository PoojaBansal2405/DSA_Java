public class MaxSubArraySum{
    public static int MaxSum(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i ; j< arr.length ; j++){
                int sum = 0 ;
                for(int k = i  k <= j ; k++){
                    sum += arr[k];
                }
                if(sum > maxSum){
                    maxSum = sum;
                }
            }
        }
        return maxSum;
    }

}



//prefix sum
public class MaxSubArraySum{
    public static int MaxSum(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int prefix = new int[arr.length];

        prefix[0] = 0;
        for(int i = 1 ; i < arr.length ; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i ; j<=arr.length ; j++){
                sum = i == 0 ? prefix[j] : (prefix[j] - prefix[i-1])
            }
            if(sum > maxSum){
                maxSum = sum ;
            }
             
            
        }
    }
        return maxSum;
    }


    //Kadane's ALgorithm
    public class MaxSubArraySum{
    public static int MaxSum(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int sum = 0 ;
        for(int i = 0 ; i < arr.length ; i++){
             sum += arr[i];
             if(sum < 0){
                    sum = 0;
                }
                if(sum > maxSum){
                    maxSum = sum;
                }
                
        }
        return maxSum;
    }




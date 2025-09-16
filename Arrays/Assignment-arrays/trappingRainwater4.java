public class trappingRainwater4{

    //brute force
 public static int trappingRainWater(int[] heights){
    int width = 0;
    for(int i = 0 ; i < heights.length ; i++){
        int maxLeft = 0;

        for(int j = 0 ; j <= i ; j++){
          maxLeft = Math.max(maxLeft , heights[j]);
        }
        
        int maxRight = 0;
        for(int k =i ; k <heights.length ; k++){
            maxRight = Math.max(maxRight , heights[k]);
        }

        int level = Math.min(maxLeft , maxRight) - heights[i];
        width +=level;
    }
    return width;
}


//optimised 
    public static int trappingRainWater(int[] heights){
        int[] maxLeft = new int[heights.length];
        int[] maxRight = new int[heights.length];
        int width = 0 ;
        maxLeft[0] = heights[0];

        for(int i = 1 ; i < heights.length ; i++){
            if(heights[i] > maxLeft[i-1]){
                maxLeft[i] = heights[i];
            }else{
                maxLeft[i] = maxLeft[i-1];
            }
        }

        maxRight[heights.length - 1] = heights[heights.length - 1];
        for(int i = heights.length - 2 ; i >= 0 ; i--){
            if(maxRight[i +1] >heights[i]){
                maxRight[i]= maxRight[i+1];
            }else{
               maxRight[i] = heights[i];
            }
        }

        for(int i = 0 ; i < heights.length ; i++){
            int level = Math.min(maxRight[i] , maxLeft[i]);
            int water = level - heights[i];
            width += water;
        }
        return width;
    }
}
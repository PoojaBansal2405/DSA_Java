public class TrappingRainWater{
    public static void main(String args[]){
        int n = scn.nextInt();
        int[] arr = new int[n];
        int[] rightMax = new int[n];
        int[] leftMax = new int[n];


    }
}

leftMax[0] = height[0]
for(int i = 1 ; i < arr.length ; i++){
   leftMax[i] = Math.max(height[i] , leftMax[i-1]);
}

rightMax[arr.length - 1] = height[arr.length - 1]
for(int i = 0 ; i < arr.length-1 ; i++){
    rightMax[i] = Math.max(height[i] , rightMax[i-1]);
}

for(int  i = 0 ; i < arr.length ; i++){
    trappedwater += Math.min(leftMax[i],rightMax[i]) - height[i];
}
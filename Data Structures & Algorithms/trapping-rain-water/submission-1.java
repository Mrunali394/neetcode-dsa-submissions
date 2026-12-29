class Solution {
    public int trap(int[] height) {
        int[] maxLeft = new int[height.length];
        int[] maxRight = new int[height.length];
        int water = 0 ;

        maxLeft[0]= height[0];
        for(int i = 1 ; i < height.length ; i++){
            maxLeft[i]=Math.max(maxLeft[i-1],height[i]);
        }
        maxRight[height.length-1] = height[height.length-1];
        for(int j = height.length - 2 ; j >= 0 ; j--){
            maxRight[j]=Math.max(maxRight[j+1],height[j]);
        }

        for(int k = 0 ; k < height.length ; k++){
            int currentWater = Math.min(maxLeft[k], maxRight[k])-height[k];
            if(currentWater>0){
                water = water + currentWater;
            } 
        }
        return water;



        // int water = 0;

        // for (int i = 0 ; i < height.length ; i++){
        //     int maxright = 0;
        //     int maxleft = 0 ;
        //     for (int j=0 ; j<i ; j++){
        //         if(maxleft<height[j]){
        //             maxleft = height[j];
        //         }
        //     }
        //     for (int k = i+1 ; k < height.length ; k++){
        //         if(maxright<height[k]){
        //             maxright = height[k];
        //         }
        //     }
        //     int currentWater = Math.min(maxleft , maxright) - height[i];   
        //     if(currentWater>0){
        //         water = water + currentWater;
        //     }        
        // }
        // return water;
    }
}

class Solution {
    public int maxArea(int[] heights) {
        int max = 0 ;
        // Brute Force
        // for(int i = 0 ; i<heights.length ; i++){
        //     for(int j = 1 ; j<heights.length ; j++){
        //       int width = j-i;
        //       int height= Math.min(heights[i],heights[j]);
        //       int current = width * height ;
        //       if(current >max ){
        //         max = current ;
        //       }
        //     }
        // }

        //Two Pointer
        int left = 0 ; 
        int right = heights.length-1;
        while(left<right){
            int width = right - left;
            int height = Math.min(heights[right],heights[left]);
            int current = width * height ;
            if(current >max ){
              max = current ; 
            }
            if(heights[left]<heights[right]){
                left++;
            }else{
                right--;
            }
        }
        return max;
    }
}

class Solution {
    public int maxArea(int[] heights) {
        int ans = 0;
        int l = 0;
        int r = heights.length-1;

        while(l<r){
            int w=r-l;
            int h=Math.min(heights[l],heights[r]);
            int wa=h*w;
            ans=Math.max(ans,wa);

            if(heights[l]<heights[r]){
                l++;
            }
            else {
                r--;
            }
        }
        return ans;
    }
}
 // int l=0;
        // int r=heights.length-1;
        // int ans=0;

        // while(l<r){
        //     int w=r-l;
        //     int h=Math.min(heights[l],heights[r]);
        //     int wa=w*h;
        //     ans=Math.max(ans,wa);

        //     if(heights[l]<heights[r]){
        //         l++;
        //     }else{
        //         r--;
        //     }

        // }
        // return ans;
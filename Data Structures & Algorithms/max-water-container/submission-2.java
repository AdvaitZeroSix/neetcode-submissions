class Solution {
    public int maxArea(int[] heights) {
        int l,r;
        l=0;
        r=heights.length-1;
        int height=Math.min(heights[l],heights[r]);
        int maxvol=height*(r-l);
        while(l<r){
            if(heights[l]<heights[r]){
                l++;
            }
            else{
                r--;
            }
            height=Math.min(heights[l],heights[r]);
            maxvol=Math.max(maxvol,height*(r-l));
        }
        return maxvol;
    }
}

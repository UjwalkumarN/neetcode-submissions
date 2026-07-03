
class Solution {
    public int maxArea(int[] height) {
        int lp=0;
        int rp = height.length-1;
        int maxVol = 0; 
        while(lp < rp){
            int ht = Math.min(height[lp],height[rp]);
            int width = rp - lp;
            int currVol = ht * width;
            maxVol = Math.max(currVol,maxVol);
            if (height[lp] < height[rp]) {
                lp++;
            } else {
                rp--;
            }
        }
        return maxVol;
    }
}

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int lp = 0;
        int rp=nums.length-1;

        while(lp < rp){
            int currSum = nums[lp] + nums[rp];

            if(currSum == target){
                return new int[] {lp+1, rp+1};
            }
            else if(currSum < target){
                lp++;
            }else{
                rp--;
            }
           
        }
        return new int[0];
    }
}

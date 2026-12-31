class Solution {
    public int missingNumber(int[] nums) {
        int xorResult = nums.length;

        for(int i=0 ; i<nums.length ; i++){
            xorResult ^= i;
            xorResult ^= nums[i];
        }
        return xorResult;
    }
    
}
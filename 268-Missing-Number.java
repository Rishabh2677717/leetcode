class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int sumN= n*(n+1)/2;
        int Asum=0;
        for(int i =0;i<nums.length;i++){
           Asum+=nums[i];
        }
        int result= sumN-Asum;
        return result;
    }
}
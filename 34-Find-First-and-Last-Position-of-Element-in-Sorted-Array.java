class Solution {
    static int lower(int []nums,int target){
        int low = 0;
        int high =nums.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]>=target){
                high= mid-1;
            }
            else{
                low = mid+1;
            }
          
        }
          return low;
    }
    static int upper(int []nums,int target){
        int low = 0;
        int high =nums.length-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]>target){
                high= mid-1;
            }
            else{
                low = mid+1;
            }
           
        }
         return low;
    }
    public int[] searchRange(int[] nums, int target) {
        int first = lower(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int  last = upper(nums,target)-1;
        return new int[]{ first , last };
    }
}
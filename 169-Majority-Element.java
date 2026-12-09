class Solution {
    public int majorityElement(int[] nums) {
        int el =0;
        int count =0;
        int count2 =0;
        for(int i =0;i<nums.length;i++){
            if(count==0){
                count =1;
                el= nums[i];
            }
            else if(nums[i]==el){
                count++;
            }
            else{
                count--;
            }
        }
for(int j =0;j<nums.length;j++){
    if(nums[j]==el){
        count2++;
    }
}
if(count2>nums.length/2){
    return el;
}
return -1;
    }
}
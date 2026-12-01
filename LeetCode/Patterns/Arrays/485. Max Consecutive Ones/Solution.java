class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                j++;
            }
            else{
                j=0;
            }
            if(j>count) count=j;
        }
        return count;
    }
}
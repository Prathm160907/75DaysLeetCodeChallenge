class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] updated = nums.clone();

        while(k!=0){
            for(int i=0;i<nums.length;i++){
                if(i>0){
                    if(nums[i]>nums[i-1]){
                        updated[i]++;
                    }
                }
                if(i<nums.length-1){
                    if(nums[i] <= nums[i + 1]){
                        updated[i]--;
                    }
                }
            }
            nums = updated.clone();
            k--;
        }
        
        return nums;
    }
}
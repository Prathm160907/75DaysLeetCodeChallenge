class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefix[] = new long[n];
        long suffix[] = new long[n];
        prefix[0] = nums[0];
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] + nums[i];
        }
        suffix[n-1] = nums[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i] = suffix[i+1]+nums[i];
        }
        long min = Long.MAX_VALUE;
        int i =0;
        for(int j=0;j<n-1;j++){
            long al =( prefix[j] / (j+1));
            long ar =( suffix[j+1] / (n-j-1));
            long r = Math.abs(al-ar);
            if(r<min){
                min = r;
                i = j;
            }
        }
        if(Math.abs(0-suffix[0]/n)<min){
            min = Math.abs(0-suffix[0]/n);
            i= n-1;
        }
        return i;
    }
}
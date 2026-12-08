class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        if(n==0 || n==1){
            return 0;
        }
        long totalsum=0;
        for(int i=0;i<n;i++){
            totalsum+=nums[i];
        }

        long minavg = Long.MAX_VALUE;
        int ans = 0;
        long prefix = 0;
        for(int i=0;i<n;i++){
            long suffix = 0;
            long prefixavg = 0;
            long suffixavg = 0;
            long diff = 0; 

            prefix+=nums[i];

            prefixavg=prefix/(i+1);

            suffix=totalsum-prefix;

            if (n - (i + 1) == 0) {
                suffixavg = 0;
            } else {
                suffixavg = suffix / (n - (i + 1));
            }
            diff = Math.abs(prefixavg - suffixavg);
            if (diff < minavg) {
                minavg = diff;
                ans = i;
            }
        }
        return ans;
    }
}













/*
class Solution {
    public int minimumAverageDifference(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return 0;
        }
        long minavg = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            long prefix = 0;
            long suffix = 0;
            long prefixavg = 0;
            long suffixavg = 0;
            long diff = 0;
            for (int j = 0; j <= i; j++) {
                prefix += nums[j];
            }
            prefixavg = prefix / (i + 1);
            for (int k = i + 1; k < nums.length; k++) {
                suffix += nums[k];
            }
            if (nums.length - (i + 1) == 0) {
                suffixavg = 0;
            } else {
                suffixavg = suffix / (nums.length - (i + 1));
            }

            diff = Math.abs(prefixavg - suffixavg);
            if (diff < minavg) {
                minavg = diff;
                ans = i;
            }
        }
        return ans;
    }
}
*/
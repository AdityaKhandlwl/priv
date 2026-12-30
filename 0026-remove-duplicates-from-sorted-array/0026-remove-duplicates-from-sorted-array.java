class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0;
        int j = 1;
        int res = 1;
        int n = nums.length;

        while (j<n) {
            if (nums[j] == nums[j-1]){
                j++;
            } else {
                nums[i+1] = nums[j];
                i++;
                res++;
                j++;
            }
        }
        return res;
    }
}
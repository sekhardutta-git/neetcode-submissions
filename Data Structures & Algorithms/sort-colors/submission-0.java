class Solution {
    private int l;

    public void sortColors(int[] nums) {
         l = 0;
        sort(nums,0);
        sort(nums,1);
        sort(nums,2);
    }

    private void sort(int[] nums, int currNum){
        int r = nums.length-1;
        while(l<r){
            while(l<r && nums[l]==currNum){
                l++;
            }
             while(l<r && nums[r]!=currNum){
                r--;
            }
            int t = nums[r];
            nums[r]=nums[l];
            nums[l] = t;
        }
    }
}
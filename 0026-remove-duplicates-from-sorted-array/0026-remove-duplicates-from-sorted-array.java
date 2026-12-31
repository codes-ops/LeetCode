class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int[] temp = new int[n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            
            if (i == 0 || nums[i] != nums[i - 1]) {
                temp[j] = nums[i];
                j++;
            }
        }
        for (int i = 0; i < j; i++) {
            nums[i] = temp[i];
        }
        return j;



    }
}

// int left = 0;
//         int right = 1;
//         int k = 0;
//         while(left<=n){
//             if(nums[left]==nums[right]){
//                 k++;
//             }
//         }
//         left++;
//         right++;
//         return k;




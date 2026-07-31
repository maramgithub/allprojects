class Solution {
    public static void main(String a[]) {
        int[] nums = new int[]{ 2, 7, 11, 15 };
        int target = 9;
        int i, j, result;
        System.out.println(nums.length);
        for (i = 0; i < nums.length; i++) {
            for (j = i + 1; j < nums.length; j++) {
                result = nums[i] + nums[j];
                if (result == target) {
                    System.out.println("[" + i + "," + j + "]");
                }
            }
        }
    }
}
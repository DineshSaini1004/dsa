class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> ab = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(ab.contains(nums[i]))return true;
            ab.add(nums[i]);
        }
        return false;
    }
}
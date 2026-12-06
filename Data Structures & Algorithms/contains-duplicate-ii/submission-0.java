class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        for(int i=0; i<nums.length; i++) {
            HashSet<Integer> set = new HashSet<>();
            for(int j=i; j<nums.length && j<=i+k; j++) {
                if(set.contains(nums[j])) return true;
                set.add(nums[j]);
            }
        }
        return false;
    }
}
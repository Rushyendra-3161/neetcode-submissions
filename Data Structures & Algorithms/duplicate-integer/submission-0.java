class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
        HashSet<Integer> h = new HashSet<>();

        for(int i : nums){
            if(!h.add(i)) return true;
        }

        return false;
    }
}
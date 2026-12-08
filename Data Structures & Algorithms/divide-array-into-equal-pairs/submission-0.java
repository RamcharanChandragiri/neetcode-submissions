class Solution {
    public boolean divideArray(int[] nums) {
       Set<Integer> unpaired = new HashSet<>();

        for (int num : nums) {
            if (!unpaired.add(num)) {
                unpaired.remove(num);
            }
        }

        return unpaired.isEmpty(); 
    }
}
class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seent = new HashSet<>();
        for(int num: nums){
            if (seent.contains(num)){
                return true; // dupe found
            }
            seent.add(num); 
        }
        return false;
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> nm = new HashMap<Integer,Integer>();
        for(int i=0 ; i<nums.length ; i++){
            int num_req = target - nums[i];
            if ( nm.containsKey(num_req)){
                int[] arr = {nm.get(num_req),i};
                return arr;
            }
            nm.put(nums[i],i);
        }
        return null;
    }
}
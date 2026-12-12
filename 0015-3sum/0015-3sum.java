class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set= new HashSet<>();

        for(int i=0;i<nums.length;i++){
            HashSet<Integer> hash= new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                int third= -(nums[i] + nums[j]);

                if(hash.contains(third)){
                    List<Integer>list =Arrays.asList(nums[i], nums[j], third);
                    Collections.sort(list);

                    set.add(list);
                }
                hash.add(nums[j]);
            }
        }
        return new ArrayList<>(set);
    }
}
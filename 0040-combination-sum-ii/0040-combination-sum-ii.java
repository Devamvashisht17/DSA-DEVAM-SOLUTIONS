class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans= new ArrayList<>();
        Arrays.sort(candidates);
        List<Integer> ds= new ArrayList<>();
        helper(0, candidates, target, ans, ds);
        return ans;
    }
    public void helper(int ind, int[] nums, int target, List<List<Integer>> ans, List<Integer> ds){
        if(target ==0){
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=ind;i<nums.length;i++){
            if(i > ind && nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] > target){
                break;
            }
            ds.add(nums[i]);
            helper(i+1, nums, target-nums[i], ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}
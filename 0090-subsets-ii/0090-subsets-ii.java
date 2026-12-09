class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> ds= new ArrayList<>();
        solve(0, nums, ans, ds);
        return ans;
    }
    public void solve(int ind, int[] nums, List<List<Integer>> ans, List<Integer> ds){
        ans.add(new ArrayList<>(ds));
        for(int i=ind;i<nums.length;i++){
            if(i> ind && nums[i] == nums[i-1]){
                continue;
            }
            ds.add(nums[i]);
            solve(i+1, nums, ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}
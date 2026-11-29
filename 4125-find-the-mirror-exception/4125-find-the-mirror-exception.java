class Solution {
    public int findMirrorException(int[] nums) {
        boolean [] arr= new boolean[101];

        for(int i=0;i<nums.length;i++){
            arr[nums[i]] = true;
        }

        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int rev=0;
            while(num>0){
                int rem= num%10;
                rev=rev*10 +rem;
                num=num/10;
            }
            if(!arr[rev]){
                return nums[i];
            }
        }
        return -1;
    }
}
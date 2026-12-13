class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int left=0;
        int count=0;
        int avg=0;
        int sum=0;

        for(int i=0;i<arr.length;i++){
            sum= sum+arr[i];

            if(i-left+1>k){
                sum=sum-arr[left];
                left++;
            }
            if(i-left+1==k){
                avg= sum/k;
                if(avg>=threshold){
                    count++;
                }
            }
        }
        return count;

    }
}
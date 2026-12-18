class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int n= g.length;
        int m= s.length;

        int child=0;
        int cookie=0;

        int count=0;
        while(child < n && cookie<m){
            if(g[child] <= s[cookie]){
                child++;
                count++;
            }
            cookie++;
        }
        return count;
    }
}
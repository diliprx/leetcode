class Solution {
    public long subArrayRanges(int[] a) {
         int n=a.length;
        long res=0;
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                min=Math.min(min,a[j]);
                max=Math.max(max,a[j]);
                res+=(max-min);
            }

        }
        return res;
    }
}
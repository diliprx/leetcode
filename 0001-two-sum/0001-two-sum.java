class Solution {
    public int[] twoSum(int[] a, int k) {
        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                if(i!=j && a[i]+a[j]==k){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{0,0};
    }
}
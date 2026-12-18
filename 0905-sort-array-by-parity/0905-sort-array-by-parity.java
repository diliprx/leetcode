class Solution {
    public int[] sortArrayByParity(int[] a) {
        int l=0,r=a.length-1;
        while(l<r){
            while(l<r && (a[l]&1)==0){
                l++;
            }
            while(l<r && (a[r]&1)!=0){
                r--;
            }
            if(l<r){
                int c=a[l];
                a[l]=a[r];
                a[r]=c;
                l++;
                r--;
            }
        }
        return a;
    }
}
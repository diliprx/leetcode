class Solution {
    public int findCenter(int[][] s) {
        if(s[0][0] == s[1][0] || s[0][0] == s[1][1]){
            return s[0][0];
        }
        return s[0][1];
    }
}
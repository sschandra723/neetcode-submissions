class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int[]nums:matrix){
            for(int num:nums){
                if(target==num){
                    return true;
                }
            }
        }
        return false;
    }
}

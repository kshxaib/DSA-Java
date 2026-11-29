class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int low = 0;
        int high = n * m - 1;                              // Total elements = n * m

        while(low <= high){
            int mid = low + (high - low)/2;

            // Map 1D index mid to 2D coordinates
            int row = mid / m;
            int col = mid % m;

            int element = matrix[row][col];

            if(element == target){
                return true;                               // Target found
            } else if(element < target){
                low = mid + 1;                             // Target in right half
            } else {
                high = mid - 1;                            // Target in left half
            }
        }

        return false;                                      // Target not found
    }
}
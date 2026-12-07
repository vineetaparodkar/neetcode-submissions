class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        boolean result = false;
        // for(int row=0;row<matrix.length; row++){
        //     result = binarySearch(matrix[row], target);
        //     if(result) return true;
        // }
        // return result;
        int size = matrix.length * matrix[0].length;
        int low = 0;
        int high = size-1;
        while(low<=high){
            int mid = (low+high)/2;
            int row = mid/matrix[0].length;
            int col = mid%matrix[0].length;
            int midVal = matrix[row][col];
            if(target <midVal) high= mid-1;
            else if (target>midVal) low=mid+1;
            else return true;
        }
        return false;
    }

    // public boolean binarySearch (int[] arr, int target){
    //     int size = arr.length;
    //     int low = 0;
    //     int high = size-1;
    //     while(low<=high){
    //         int mid = (low+high)/2;
    //         if(target <arr[mid]) high= mid-1;
    //         else if (target>arr[mid]) low=mid+1;
    //         else return true;
    //     }
    //     return false;
    // }
}
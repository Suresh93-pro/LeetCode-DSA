class Solution {
    public boolean validMountainArray(int[] arr) {

        if(arr.length<3) {
            return false;
        }

        int start =0;
        int end = arr.length-1;

        int mid = start;

        while(mid<end && arr[mid]<arr[mid+1]) {
            mid++;
        }

        if(mid==start || mid==end) {
            return false;
        }

        while(mid<end && arr[mid]>arr[mid+1]) {
            mid++;
        }

        return mid==end;

    }
}
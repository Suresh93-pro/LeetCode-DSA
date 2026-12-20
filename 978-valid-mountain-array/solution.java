class Solution {
    public boolean validMountainArray(int[] arr) {
    
    if(arr.length<=3) {
        return false;
    }
    int start =0;
    int end = arr.length-1;

    int mid = (start+end)/2;

    if((arr[start]<arr[mid] && arr[mid] > arr[end]) || (arr[start]<arr[mid+1] && arr[mid+1] > arr[end]) || (arr[start]<arr[mid-1] && arr[mid-1] > arr[end])) {
        return true;
    }
    return false;
        
    }
}
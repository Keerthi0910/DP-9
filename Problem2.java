//https://leetcode.com/problems/russian-doll-envelopes/

// LIS approach
// first sort aenvelopes array for wodth so we dont need to consider that scenario, next we need to consider heights alone
// create and arr and add elements heights in increasing order , when its not increasing just replace the next highest element in the array already added (since we are not asked to return exact enevelopes but just lenght
// this works as the next height element is its in end it will be replaced and next order elements have high probability to be added to array
// O(n) space complexity
// O(nlogn) binary search + O(n) one pass , total O(nlogn) timecomplexity
class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int n = envelopes.length;
        Arrays.sort(envelopes, (a,b)->{
            if(a[0] == b[0]){
                return b[1] - a[1]; // Descending height for same width
            }
            return a[0] - b[0]; // Ascending width
        });

      
        int[] arr = new int[n];
        arr[0] = envelopes[0][1];
        int size = 1;

       for(int i = 1 ; i < n ; i++) {
        int currValue = envelopes[i][1];
        if(currValue > arr[size-1]){
            arr[size] = currValue;
            size++;
        } else {
            int index = binarySearch(arr, size , currValue);
            arr[index] = currValue;
        }

       }
       return size;
    }

    public int binarySearch(int[] arr, int size, int currValue){
        int index = -1;
         int minMax = currValue; 

        int left = 0;
        int right = size;

        while(left<right){
            int mid = left + (right-left)/2;

            if(arr[mid] >= currValue){
                minMax = Math.min(arr[mid], minMax);
                index = mid;
                right = mid;
            } else {
                left = mid+1;

            }
        }

        return index;
    }
}

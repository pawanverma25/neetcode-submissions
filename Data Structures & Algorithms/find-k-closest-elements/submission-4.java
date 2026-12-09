class Solution {
    private int findIndexByBinarySearch(int []arr, int el){
        int lo = 0, hi = arr.length - 1;
        while(lo < hi){
            int mid = (hi - lo)/2 + lo;
            if(arr[mid] < el) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int idx = findIndexByBinarySearch(arr, x);
        int l = idx - 1, r = idx;
        LinkedList<Integer> res = new LinkedList<>();
        while(res.size() < k){
            int diffl = l < 0 ? Integer.MAX_VALUE : Math.abs(arr[l] - x);
            int diffr = r >= arr.length ? Integer.MAX_VALUE : Math.abs(arr[r] - x);
            if(diffl > diffr){
                res.addLast(arr[r++]);
            } else {
                res.addFirst(arr[l--]);
            }
        }
        return res;
    }
}
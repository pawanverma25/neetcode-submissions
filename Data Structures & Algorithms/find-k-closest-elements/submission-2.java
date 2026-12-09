class Solution {
    private int findIndexByBinarySearch(int []arr, int el){
        int lo = 0, hi = arr.length - 1;
        while(lo < hi){
            int mid = (hi - lo + 1)/2 + lo;
            if(arr[mid] > el) hi = mid - 1;
            else lo = mid;
        }
        return lo;
    }
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int idx = findIndexByBinarySearch(arr, x);
        int l, r;
        if(idx < arr.length - 1){
            if(idx > 0){
                if(x - arr[idx - 1] < arr[idx + 1] - x){
                    l = idx - 1;
                    r = idx;
                } else {
                    l = idx;
                    r = idx + 1;
                }
            } else {
                l = idx;
                r = idx + 1;
            }
        } else {
            l = idx - 1;
            r = idx;
        }
        System.out.println(arr[idx]);
        Deque<Integer> q = new LinkedList<>();
        while(q.size() < k){
            int diffl = l < 0 ? Integer.MAX_VALUE : Math.abs(arr[l] - x);
            int diffr = r >= arr.length ? Integer.MAX_VALUE : Math.abs(arr[r] - x);
            if(diffl > diffr){
                q.offerLast(arr[r]);
                r++;
            } else {
                q.offerFirst(arr[l]);
                l--;
            }
        }
        return q.stream().toList();
    }
}
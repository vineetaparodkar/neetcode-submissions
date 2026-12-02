class KthLargest {

    int k;

    PriorityQueue<Integer> pq = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        for(int num: nums){
            pq.offer(num);
            if(pq.size()>k){
                pq.remove();
            }
        }
    }
    
    public int add(int val) {
        pq.offer(val);
        if(pq.size()>k){
            pq.remove();
        }

        return pq.size()>0?pq.peek():0;
    }
}

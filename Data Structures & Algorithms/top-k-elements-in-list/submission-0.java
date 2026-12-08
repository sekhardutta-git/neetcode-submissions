class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> freq = new HashMap<>();
for(int n:nums){
   freq.put(n,freq.getOrDefault(n,0)+1);
}

        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.comparingInt(freq::get));
        for(int n :freq.keySet()){
            heap.offer(n);
            if(heap.size()>k){
                heap.poll();
            }
        }
        int[] output = new int[k];
        int i=0;
        while(!heap.isEmpty()){
            output[i++] = heap.poll();
        }
        return output;
    }
}

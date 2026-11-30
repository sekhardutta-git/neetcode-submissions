class LRUCache {
    private int capacity;
    private Map<Integer,Node> cache;
    private Node head = new Node(-1,-1);
    private Node tail = new Node(-1,-1);

    private static class Node{
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key,int value){
            this.key = key;
            this.value = value;
        }
    }

    public LRUCache(int capacity) {
        this.cache = new HashMap<>(capacity);
        this.capacity = capacity;
        this.head.next = tail;
        this.tail.prev = head;
    }
    
    public int get(int key) {
        Node n = cache.get(key);
        if(n!=null){
            remove(n);
            addFirst(n);
            return n.value;
        }
      return -1;
    }
    
    public void put(int key, int value) {
        Node n = cache.get(key);
        if(n != null){
           n.value = value;
           remove(n);
        }else{
            if(capacity == cache.size()){
                cache.remove(tail.prev.key);
                remove(tail.prev);
            }
          n = new Node(key,value);
          cache.put(key,n);
        }  

         addFirst(n);
    }

    private void remove(Node n){
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    private void addFirst(Node n){
        head.next.prev = n;
        n.next = head.next;
        head.next = n;
        n.prev = head;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
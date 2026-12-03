class LRUCache {
    class Node {
        int key;
        int val;
        Node next;
        Node prev;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    int cap;
    HashMap<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        cap = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        if(map.containsKey(key)){
            Node existingNode = map.get(key);
            int val = existingNode.val;

            map.remove(key);
            deleteNode(existingNode);

            addNode(existingNode);

            map.put(key, head.next);
            return val;
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node existingNode = map.get(key);
            map.remove(key);
            deleteNode(existingNode);
        }

        if(map.size() == cap){
            map.remove(tail.prev.key);                     // Evict LRU node (right before tail)
            deleteNode(tail.prev);
        }

        addNode(new Node(key, value));                     // Add new node at MRU position
        map.put(key, head.next);
    }

    public void addNode(Node newNode){
        Node temp = head.next;
        newNode.next = temp;
        newNode.prev = head;

        head.next = newNode;
        temp.prev = newNode;
    }

    public void deleteNode(Node node){
        Node prevNode = node.prev;
        Node nextNode = node.next;

        prevNode.next = nextNode;
        nextNode.prev = prevNode;
    }
}
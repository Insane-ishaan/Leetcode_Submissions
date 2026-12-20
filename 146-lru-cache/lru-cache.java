class LRUCache {
    class Node {
        Node prev;
        int key;
        int val;
        Node next;

        public Node(int key, int val) {
            this.prev = null;
            this.key = key;
            this.val = val;
            this.next = null;
        }
    }

    private HashMap<Integer, Node> mp;
    private int C;
    private Node dummy;
    private Node itr;

    public LRUCache(int capacity) {
        dummy = new Node(-1, -1);
        itr = dummy.next;
        mp = new HashMap<>();
        C = capacity;
    }

    public int get(int key) {
        if (mp.containsKey(key)) {
            Node MRUToBe = mp.get(key);
            if (MRUToBe == itr) {
                return MRUToBe.val;
            }
            removeNode(MRUToBe);
            addNode(MRUToBe);
            return MRUToBe.val;
        }

        return -1;
    }

    private void addNode(Node node) {
        if (itr == null) {
            dummy.next = node;
            node.prev = dummy;
            itr = node;
            return;
        }
        node.prev = itr;
        itr.next = node;
        node.next = null;
        itr = node;
        mp.put(node.key, node);
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;

        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            itr = node.prev;
        }

        mp.remove(node.key);
    }

    public void put(int key, int value) {
        Node newNode = new Node(key, value);
        if (dummy.next == null) {
            addNode(newNode);
            mp.put(key, newNode);
        } else {
            if (mp.containsKey(key)) {
                removeNode(mp.get(key));
            } else if (C == mp.size()) {
                removeNode(dummy.next);
            }

            itr.next = newNode;
            newNode.prev = itr;
            itr = newNode;
            mp.put(key, newNode);
        }

    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
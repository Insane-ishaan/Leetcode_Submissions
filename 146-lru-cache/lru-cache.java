class LRUCache {
    class Pair {
        int k;
        int v;

        public Pair(int k, int v) {
            this.k = k;
            this.v = v;
        }
    }

    List<Pair> ls;
    int C;

    public LRUCache(int capacity) {
        ls = new ArrayList<>();
        C = capacity;
    }

    public int get(int key) {
        for (int i = ls.size() - 1; i >= 0; i--) {
            Pair p = ls.get(i);
            if (p.k == key) {
                Pair newPrtry = ls.remove(i);
                ls.add(newPrtry);
                return newPrtry.v;
            }
        }

        return -1;
    }

    public void put(int key, int value) {
        for (int i = ls.size() - 1; i >= 0; i--) {
            Pair p = ls.get(i);
            if (p.k == key) {
                ls.remove(i);
                ls.add(new Pair(key, value));
                return;
            }
        }

        if (C == ls.size()) {
            ls.remove(0);
            ls.add(new Pair(key, value));
        } else {
            ls.add(new Pair(key, value));
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
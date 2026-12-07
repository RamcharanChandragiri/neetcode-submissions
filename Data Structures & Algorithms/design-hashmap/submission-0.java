class MyHashMap {

    private static class ListNode {
        int key;
        int value;
        ListNode next;

        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private static final int BUCKET_COUNT = 769;
    private final ListNode[] buckets;

    public MyHashMap() {
        buckets = new ListNode[BUCKET_COUNT];
        for (int i = 0; i < BUCKET_COUNT; i++) {
            buckets[i] = new ListNode(-1, -1); // Dummy head
        }
    }

    private int hash(int key) {
        return key % BUCKET_COUNT;
    }

    public void put(int key, int value) {
        int idx = hash(key);
        ListNode prev = buckets[idx];
        ListNode curr = prev.next;

        while (curr != null) {
            if (curr.key == key) {
                curr.value = value;
                return;
            }
            prev = curr;
            curr = curr.next;
        }

        prev.next = new ListNode(key, value);
    }

    public int get(int key) {
        int idx = hash(key);
        ListNode curr = buckets[idx].next;

        while (curr != null) {
            if (curr.key == key) {
                return curr.value;
            }
            curr = curr.next;
        }

        return -1;
    }

    public void remove(int key) {
        int idx = hash(key);
        ListNode prev = buckets[idx];
        ListNode curr = prev.next;

        while (curr != null) {
            if (curr.key == key) {
                prev.next = curr.next;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
    }
}
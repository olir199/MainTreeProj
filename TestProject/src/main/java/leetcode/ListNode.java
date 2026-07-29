package leetcode;

public class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        ListNode other = (ListNode) obj;
        ListNode current1 = this;
        ListNode current2 = other;

        while (current1 != null && current2 != null) {
            if (current1.val != current2.val) {
                return false;
            }
            current1 = current1.next;
            current2 = current2.next;
        }

        // Both should be null at the end (same length)
        return current1 == null && current2 == null;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        ListNode current = this;
        while (current != null) {
            hash = (int) (hash * 31 + current.val);
            current = current.next;
        }
        return hash;
    }
}

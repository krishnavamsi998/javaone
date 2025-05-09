package cheatsheets.striver.linkedList;


class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
        next = null;
    }
}

class ReverseLinkedListInKGroups {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode end = head, start = dummy;
        while(end != null) {
            for(int i = 0; i<k; i++) {
                if(end == null)return dummy.next;
                end = end.next;
            }
            ListNode nextStart = start.next;
            start.next = reverse(start.next, end);
            start = nextStart;
        }
        return dummy.next;
    }

    private ListNode reverse(ListNode start, ListNode end) {
        ListNode prev = end;
        while(start != end) {
            ListNode next = start.next;
            start.next = prev;
            prev = start;
            start = next;
        }
        return prev;
    }
}
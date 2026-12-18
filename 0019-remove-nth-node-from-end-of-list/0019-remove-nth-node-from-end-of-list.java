// two pointers
// second pointer at k
// first pointer at 1
// move them parallely when second pointer reaches null, the node needs to be removed is first pointer

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr1 = head;
        ListNode curr2 = head;

        // make distance between curr2 and curr1 as n
        while(curr2 != null && --n > 0){
            curr2 = curr2.next;
        }

        // invalid head
        if(n > 0)return null;
        // head needs to be removed
        if(curr2 == null || curr2.next == null){
            return head.next;
        }

        ListNode prev = null;
        while(curr2.next != null){
            prev = curr1;

            curr1 = curr1.next;
            curr2 = curr2.next;
        }

        // remove curr1
        if(prev == null)return null;
        prev.next = curr1.next;

        return head;
    }
}
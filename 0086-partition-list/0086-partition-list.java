// linkedlist1 -> nodes lesser than x
// linkedlist2 -> nodes greater than x

class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode lesser = new ListNode();
        ListNode greater = new ListNode();

        ListNode curr = head, l = lesser, g = greater;

        while(curr != null){
            if(curr.val < x){
                l.next = new ListNode(curr.val);
                l = l.next;
            }
            else{
                g.next = new ListNode(curr.val);
                g = g.next;
            }

            curr = curr.next;
        }

        // connect two nodes
        l.next = greater.next;

        return lesser.next;
    }
}
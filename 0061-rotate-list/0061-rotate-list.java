/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        // capture the values
        List<Integer> list = new ArrayList<>();

        ListNode curr = head;
        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
        }

        if(list.size() == 0)return null;

        // rotate the list k times
        k = k%list.size();

        // create the answer linkedlist
        ListNode dummy = new ListNode();
        ListNode result = dummy;

        // fill the rotate element first
        int idx = list.size()-k;

        while(idx < list.size()){
            result.next = new ListNode(list.get(idx));
            result = result.next;
            idx++;
        }

        // fill from 0 to idx
        int i=0;
        while(i < list.size()-k){
            result.next = new ListNode(list.get(i));
            result = result.next;
            i++;
        }

        return dummy.next;
    }
}
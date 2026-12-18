class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode();
        ListNode result = dummy;

        ListNode curr1 = list1;
        ListNode curr2 = list2;

        while(curr1 != null && curr2 != null){
            if(curr1.val < curr2.val){
                result.next = new ListNode(curr1.val);
                curr1 = curr1.next;
            }
            else{
                result.next = new ListNode(curr2.val);
                curr2 = curr2.next;
            }

            result = result.next;
        }

        // add left out
        if(curr1 != null)result.next = curr1;
        if(curr2 != null)result.next = curr2;

        return dummy.next;
    }
}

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
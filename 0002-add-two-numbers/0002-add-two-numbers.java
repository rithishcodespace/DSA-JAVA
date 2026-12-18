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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int remainder = 0;

        ListNode curr1 = l1;
        ListNode curr2 = l2;

        ListNode dummy = new ListNode();
        ListNode result = dummy;

        while(curr1 != null || curr2 != null){
            if(curr1 != null && curr2 != null){
                int sum = curr1.val + curr2.val + remainder;
                if(sum >= 10){
                    remainder = sum/10;
                    sum = sum%10;
                }
                else remainder = 0;
                result.next = new ListNode(sum);
            }
            else if(curr1 != null){
                int sum = curr1.val + remainder;
                if(sum >= 10){
                    remainder = sum/10;
                    sum = sum%10;
                }
                else remainder = 0;
                result.next = new ListNode(sum);
            }
            else{
                int sum = curr2.val + remainder;
                if(sum >= 10){
                    remainder = sum/10;
                    sum = sum%10;
                }
                else remainder = 0;
                result.next = new ListNode(sum);
            }

            result = result.next;
            if(curr1 != null)curr1 = curr1.next;
            if(curr2 != null)curr2 = curr2.next;
        }

        if(remainder > 0)result.next = new ListNode(remainder);

        return dummy.next;
    }
}
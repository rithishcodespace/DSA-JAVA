class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        List<Integer> list = new ArrayList<>();
        ListNode curr = head;

        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
        }

        // reverse val between left and right
        while(left-1 < right-1){
            int temp = list.get(left-1);
            list.set(left-1, list.get(right-1));
            list.set(right-1, temp);

            left++;right--;
        }

        // create new linked-list
        ListNode dummy = new ListNode();
        ListNode result = dummy;

        for(int i=0;i<list.size();i++){
            result.next = new ListNode(list.get(i));
            result = result.next;
        }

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
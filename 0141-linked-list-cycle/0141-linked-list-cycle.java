// tortoise and hare algo

// they eventually collide, since the distance between them will begin to reduce once they get into a cycle

public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode tortoise = head;
        ListNode hare = head;

        while(tortoise != null && hare != null && hare.next != null){
            tortoise = tortoise.next;
            hare = hare.next.next;
            
            if(tortoise == hare)return true;
        }
        return false;
    }
}
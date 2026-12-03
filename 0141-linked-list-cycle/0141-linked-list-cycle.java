public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;                              // Moves 1 step
            fast = fast.next.next;                         // Moves 2 steps

            if(slow == fast){
                return true;                               // Pointers met, cycle detected
            }
        }

        return false;
    }
}
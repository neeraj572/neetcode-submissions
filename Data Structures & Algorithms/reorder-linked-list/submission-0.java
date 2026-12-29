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
    public void reorderList(ListNode head) {
        //find mid
        ListNode slow = head, fast = head.next;
        while(fast !=null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow.next;
        slow.next = null;
        //reverse the 2nd half
        ListNode curr = mid;
        ListNode prev = null;
        while(curr !=null){
            ListNode front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }
        mid = prev;
        //merge both
        ListNode dummy = new ListNode(-1);
        curr = dummy;
        while(mid !=null){
            curr.next = head;
            head = head.next;
            curr = curr.next;

            curr.next = mid;
            mid = mid.next;
            curr = curr.next;
        }
        if(head !=null ) curr.next = head;
        head= dummy.next;
    }
}

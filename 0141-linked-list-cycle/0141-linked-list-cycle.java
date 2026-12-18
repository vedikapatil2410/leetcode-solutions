/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
       if(head==null || head.next==null){
        return false;
       }
       ListNode ptr=head;
       ListNode pptr=head;
       while(pptr!=null && pptr.next!=null){
        ptr=ptr.next;
        pptr=pptr.next.next;
        if(ptr==pptr){
            return true;
        }
       }
       return false;
    }
}
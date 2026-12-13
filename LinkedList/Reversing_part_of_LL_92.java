public class Reversing_part_of_LL_92 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next=next; }
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        
        if(left == right) return head;

        //skip the 1st left-1 nodes
        ListNode present = head;
        ListNode previous = null;
        for(int i = 0; present != null && i < left-1;i++){
            previous = present;
            present = present.next;

        }
        ListNode last = previous;
        ListNode newEnd = present;
        //reverse between Left and Right
        ListNode next = present.next;
        for(int i = 0; present != null&& i < right-left+1;i++){
            present.next = previous;
            previous = present;
            present = next;
            if(next != null){
                next = next.next;
            }

        }
        if(last != null){
            last.next = previous;
        }
        else head = previous;

        newEnd.next= present;
        //this head is internal implementation of leetcode
        return head;

    }
}

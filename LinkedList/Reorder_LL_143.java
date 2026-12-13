public class Reorder_LL_143 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next=next; }
    }
    
    public void reorderList(ListNode head) {
        if(head==null || head.next == null) return;

        ListNode middle = middleNode(head);
        ListNode headSecond = reverseList(middle);
        ListNode headFirst = head;

        //rearrange
        while(headFirst!=null && headSecond != null){
            ListNode temp = headFirst.next;
            headFirst.next = headSecond;
            headFirst=temp;

            temp = headSecond.next;
            headSecond.next = headFirst;
            headSecond = temp;
        }
        //set next of tail to null
        if(headFirst!=null){
            headFirst.next=null;
        }
    }
    public ListNode reverseList(ListNode head){
        if(head == null) return head;
        ListNode prev = null;
        ListNode pres = head;
        ListNode next = pres.next;
        while(pres != null){
            pres.next = prev;
            prev = pres;
            pres = next;
            if(next != null){
                next = next.next;
            }
        }
        return prev;
    }
    public ListNode middleNode(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}

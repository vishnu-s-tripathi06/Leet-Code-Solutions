public class Reverse_K_nodes_25 {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next=next; }
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k <= 1 || head == null) return head;

        while(true){
             //skip the 1st left-1 nodes
       
        ListNode last = previous;
        ListNode newEnd = present;
        //reverse between Left and Right
        ListNode next = present.next;
        for(int i = 0; present != null&& i < k;i++){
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
        
        if(present == null) break;

        previous = newEnd;
        
        }
        return head;

    }
}

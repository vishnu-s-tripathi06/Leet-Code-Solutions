public class Problem_142 {
     class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }
    //Standard Floyd's Algorithm
  
    public ListNode detectCycle(ListNode head) {

        int length = 0;
        ListNode fast = head;
        ListNode slow = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (slow == fast) {
                length = lengthCycle(slow);
                break;
            }
        }

        if (length == 0) {
            return null;
        }

        ListNode f = head;
        ListNode s = head;

        while (length > 0) {
            s = s.next;
            length--;
        }

        while (f != s) {
            f = f.next;
            s = s.next;
        }

        return f;
    }

    private int lengthCycle(ListNode node) {
        int length = 0;
        ListNode temp = node;

        do {
            temp = temp.next;
            length++;
        } while (temp != node);

        return length;
    }
            

    }


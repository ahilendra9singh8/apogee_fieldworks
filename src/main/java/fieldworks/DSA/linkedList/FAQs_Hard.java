package fieldworks.DSA.linkedList;

class ListNode2 {
    int val;
    ListNode2 next;

    ListNode2(int val, ListNode2 next1) {
        this.val = val;
        this.next = next1;
    }

    ListNode2(int val) {
        this.val = val;
        this.next = null;
    }
}


class Solution3 {

//    private ListNode2 getKthNode(ListNode2 current, int k) {
//        while (current != null && k > 1) {
//            current = current.next;
//            k--;
//        }
//        return current;
//    }
//
//    private ListNode2 reverseList(ListNode2 head) {
//        ListNode2 previous = null;
//        ListNode2 current = head;
//
//        while (current != null) {
//            ListNode2 front = current.next;
//            current.next = previous;
//            previous = current;
//            current = front;
//        }
//        return previous;
//    }
//

    /// /    1. Optimal solution
//    public ListNode2 reverseKGroup(ListNode2 head, int k) {
//        if (head == null || k <= 1) {
//            return head;
//        }
//        ListNode2 temp = head;
//        ListNode2 previousLast = null;
//        while (temp != null) {
//            ListNode2 kthNode = getKthNode(temp, k);
//            if (kthNode == null) {
//                if (previousLast != null) {
//                    previousLast.next = temp;
//                }
//                break;
//            }
//            ListNode2 nextNode = kthNode.next;
//            kthNode.next = null;
//            reverseList(temp);
//            if (temp == head) {
//                head = kthNode;
//            } else {
//                previousLast.next = kthNode;
//            }
//            previousLast = temp;
//            temp = nextNode;
//        }
//        return head;
//    }

    /// /    2.1:- Broute Force
//    public ListNode2 rotateRight(ListNode2 head, int k) {
//        if (head == null || head.next == null || k == 0) {
//            return head;
//        }
//        int length = 0;
//        ListNode2 temp = head;
//        while (temp != null) {
//            length++;
//            temp = temp.next;
//        }
//        k = k % length;
//        while (k > 0) {
//            ListNode2 secondLast = null;
//            ListNode2 last = head;
//            while (last.next != null) {
//                secondLast = last;
//                last = last.next;
//            }
//            secondLast.next = null;
//            last.next = head;
//            head = last;
//            k--;
//        }
//        return head;
//    }

////    2.2:- Optimal Approach
//    public ListNode2 rotateRight(ListNode2 head, int k) {
//        if (head == null || head.next == null || k == 0) {
//            return head;
//        }
//        int length = 1;
//        ListNode2 tail = head;
//        while (tail.next != null) {
//            tail = tail.next;
//            length++;
//        }
//        k = k % length;
//        if (k == 0) {
//            return head;
//        }
//        tail.next = head;
//        int stepsToNewTail = length - k - 1;
//        ListNode2 newTail = head;
//        for (int step = 0; step < stepsToNewTail; step++) {
//            newTail = newTail.next;
//        }
//        ListNode2 newHead = newTail.next;
//        newTail.next = null;
//        return newHead;
//    }

//    3.1:-> using two pointer
//    3.2:-> using => convert to array and sort this than convert array to linked list
//    3.3:-> watch video carefully its important.

}

public class FAQs_Hard {

    static ListNode2 buildList(int[] values) {
        ListNode2 dummy = new ListNode2(0);
        ListNode2 tail = dummy;

        for (int value : values) {
            tail.next = new ListNode2(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    static void printList(ListNode2 head) {
        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" ");
            }
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
////        1. Reverse a Linked List in Groups of K Nodes
//        int[] values = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int k = 3;
//
//        ListNode2 head = buildList(values);
//        Solution3 solution = new Solution3();
//        ListNode2 answer = solution.reverseKGroup(head, k);
//
//        printList(answer);

////        2. Rotate a Linked List to the Right by K Places
//
//        int[] values = {1, 2, 3, 4, 5};
//        int k = 2;
//        ListNode2 head = buildList(values);
//        Solution3 solution = new Solution3();
//        ListNode2 answer = solution.rotateRight(head, k);
//        printList(answer);

////        3. Merge Two Sorted Linked Lists
//        int[] arr1 = {1, 2, 4};
//        int[] arr2 = {1, 3, 4};
//        ListNode2 list1 = buildList(arr1);
//        ListNode2 list2 = buildList(arr2);
//        Solution3 sol = new Solution3();
//        ListNode2 head = sol.mergeTwoLists(list1, list2);
//        printList(head);
    }
}

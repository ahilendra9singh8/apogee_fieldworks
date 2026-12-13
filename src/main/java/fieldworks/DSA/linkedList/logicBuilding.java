package fieldworks.DSA.linkedList;

import java.util.ArrayList;
import java.util.List;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    // 1.
//    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
//        ListNode dummy = new ListNode(0);
//        ListNode tail = dummy;
//        int carry = 0;
//        while (l1 != null || l2 != null || carry > 0) {
//            int sum = carry;
//            if (l1 != null) {
//                sum += l1.val;
//                l1 = l1.next;
//            }
//            if (l2 != null) {
//                sum += l2.val;
//                l2 = l2.next;
//            }
//            int digit = sum % 10;
//            carry = sum / 10;
//            tail.next = new ListNode(digit);
//            tail = tail.next;
//        }
//        return dummy.next;
//    }

//    2.1:-Brute Force Approach
//    public ListNode segregate(ListNode head) {
//        if (head == null) {
//            return head;
//        }
//        List<Integer> evenValues = new ArrayList<>();
//        List<Integer> oddValues = new ArrayList<>();
//        ListNode current = head;
//        while (current != null) {
//            if (current.val % 2 == 0) {
//                evenValues.add(current.val);
//            } else {
//                oddValues.add(current.val);
//            }
//            current = current.next;
//        }
//        current = head;
//        for (int value : evenValues) {
//            current.val = value;
//            current = current.next;
//        }
//        for (int value : oddValues) {
//            current.val = value;
//            current = current.next;
//        }
//        return head;
//    }

    /// /    2.2
//    public ListNode segregate(ListNode head) {
//        if (head == null || head.next == null) {
//            return head;
//        }
//        ListNode evenDummy = new ListNode(0);
//        ListNode oddDummy = new ListNode(0);
//        ListNode evenTail = evenDummy;
//        ListNode oddTail = oddDummy;
//        ListNode current = head;
//        while (current != null) {
//            ListNode front = current.next;
//            current.next = null;
//            if (current.val % 2 == 0) {
//                evenTail.next = current;
//                evenTail = current;
//            } else {
//                oddTail.next = current;
//                oddTail = current;
//            }
//            current = front;
//        }
//        evenTail.next = oddDummy.next;
//        if (evenDummy.next != null) {
//            return evenDummy.next;
//        }
//        return oddDummy.next;
//    }


//    3.1:-> Approach 1: Frequency Counting
//    public ListNode sortList(ListNode head) {
//        if (head == null || head.next == null) {
//            return head;
//        }
//
//        int[] count = {0,0,0};
//        ListNode current = head;
//        while(current != null){
//            count[current.val]++;
//            current=current.next;
//        }
//
//        current=head;
//        int value = 0;
//        while (current != null){
//            while (value < 3 && count[value] == 0){
//                value++;
//            }
//
//            current.val = value;
//            count[value]--;
//            current=current.next;
//        }
//        return head;
//    }

    /// /    3.2:- Approach 2: Relinking Nodes
//    public ListNode sortList(ListNode head) {
//        if (head == null || head.next == null) {
//            return head;
//        }
//
//        ListNode zeroDummy = new ListNode(0);
//        ListNode oneDummy = new ListNode(0);
//        ListNode twoDummy = new ListNode(0);
//
//        ListNode zeroTail = zeroDummy;
//        ListNode oneTail = oneDummy;
//        ListNode twoTail = twoDummy;
//        ListNode current = head;
//
//        while (current != null) {
//            ListNode nextNode = current.next;
//            current.next = null;
//
//            if (current.val == 0) {
//                zeroTail.next = current;
//                zeroTail = zeroTail.next;
//            } else if (current.val == 1) {
//                oneTail.next = current;
//                oneTail = oneTail.next;
//            } else {
//                twoTail.next = current;
//                twoTail = twoTail.next;
//            }
//            current = nextNode;
//        }
//        zeroTail.next = (oneDummy.next != null) ? oneDummy.next : twoDummy.next;
//        oneTail.next = twoDummy.next;
//        twoTail.next = null;
//
//        if (zeroDummy.next != null) {
//            return zeroDummy.next;
//        }
//        if (oneDummy.next != null) {
//            return oneDummy.next;
//        }
//        return twoDummy.next;
//    }

////    4.1:-Approach 1
//    public ListNode removeNthFromEnd(ListNode head, int n) {
//        int length = 0;
//        ListNode current = head;
//        while(current != null){
//            length++;
//            current = current.next;
//        }
//
//        int steps = length-n;

    /// /        //firstway
    /// /        ListNode prev = new ListNode(0, head);
    /// /        for(int i=1; i<=steps; i++){
    /// /            prev = prev.next;
    /// /        }
    /// /        prev.next = prev.next.next;
    /// /        return head;
//        //second way
//        ListNode prev = head;
//        while(prev != null){
//            steps--;
//            if(steps==0){
//                break;
//            }
//            prev = prev.next;
//        }
//        prev.next=prev.next.next;
//        return head;
//    }

    /// /    4.2:- Approach 2
//    public ListNode removeNthFromEnd(ListNode head, int n) {
//        ListNode fast = head;
//        ListNode slow = head;
//        for(int i=0; i<n; i++){
//            fast=fast.next;
//        }
//
//        while (fast.next != null){
//            fast=fast.next;
//            slow=slow.next;
//        }
//        slow.next = slow.next.next;
//        return head;
//    }

//    5.1:-> Brute Force Approach(usimg stack)

//    5.2:-> Optimal Approach 1->2->3->4->5
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode current = head;
        while (current != null){
            ListNode front = current.next;
            current.next=prev;
            prev=current;
            current=front;
        }
        return prev;
    }
}

class logicBuilding {
    static ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    static void printList(ListNode head) {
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
//        1.Add Two Numbers in Linked Lists
//        int[] first = {9, 9, 9};
//        int[] second = {1};
//        ListNode l1 = buildList(first);
//        ListNode l2 = buildList(second);
//        Solution solution = new Solution();
//        ListNode answer = solution.addTwoNumbers(l1, l2);
//        printList(answer);

////        2.Segregate odd and even nodes in Linked List
//        int[] values = {1, 2, 3, 4, 5, 6};
//        ListNode head = buildList(values);
//        Solution solution = new Solution();
//        ListNode answer = solution.segregate(head);
//        printList(answer);

////        3.Sort a Linked List of 0s, 1s and 2s
//        int[] arr = {1, 2, 0, 1, 2, 0, 1};
//        ListNode head = buildList(arr);
//        Solution sol = new Solution();
//        ListNode answer= sol.sortList(head);
//        printList(answer);

////        4. Remove the Nth Node from the End of a Linked List
//        int[] arr = {1, 2, 3, 4, 5};
//        int n = 2;
//        ListNode head = buildList(arr);
//        Solution sol = new Solution();
//        head = sol.removeNthFromEnd(head, n);
//        printList(head);

//        5.Reverse a Singly Linked List
        int[] arr = {1, 2, 3, 4, 5};
        ListNode head = buildList(arr);
        Solution sol = new Solution();
        head = sol.reverseList(head);
        printList(head);

    }
}

package fieldworks.DSA.linkedList;


import java.util.HashSet;
import java.util.Stack;

class ListNode1 {
    int val;
    ListNode1 next;

    ListNode1(int val) {
        this.val = val;
        this.next = null;
    }

    ListNode1(int val, ListNode1 next) {
        this.val = val;
        this.next = next;
    }
}

class Solution2 {
    public ListNode1 reverseList(ListNode1 head) {
        ListNode1 prev = null;
        ListNode1 current = head;
        while (current != null) {
            ListNode1 front = current.next;
            current.next = prev;
            prev = current;
            current = front;
        }
        return prev;
    }


//    //    1.1:->
//    public ListNode1 addOne(ListNode1 head) {
//        head = reverseList(head);
//        int carry = 1;
//        ListNode1 current = head;
//        ListNode1 prev = null;
//        while (current != null && carry > 0) {
//            int sum = current.val + carry;
//            current.val = sum % 10;
//            carry = sum / 10;
//            prev = current;
//            current = current.next;
//        }
//        if (carry > 0) {
//            prev.next = new ListNode1(carry);
//        }
//        head = reverseList(head);
//        return head;
//    }

//    1.2:- recursion(imp) watch video

//    //    2.1:-> Approach 1
//    public int findMiddle(ListNode1 head) {
//        int cnt = 0;
//        ListNode1 temp = head;
//        while (temp != null){
//            cnt++;
//            temp=temp.next;
//        }
//
//        int middleIndex = cnt/2;
//        temp=head;
//        //approach 1

    /// /        for(int i=1; i<middleIndex+1; i++){
    /// /            temp=temp.next;
    /// /        }
//
//        //approach 2
//        while (middleIndex > 0) {
//            temp = temp.next;
//            middleIndex--;
//        }
//        return temp.val;
//    }

    /// /    2.2-> Approach 2
//    public int findMiddle(ListNode1 head) {
//        if(head==null) return -1;
//        ListNode1 fast = head;
//        ListNode1 slow = head;
//        while(fast != null && fast.next != null){
//            fast=fast.next.next;
//            slow=slow.next;
//        }
//        return slow.val;
//    }

//    3.1:-> using count

    /// /    3.2->
//    public ListNode1 deleteMiddle(ListNode1 head) {
//        if (head == null || head.next == null) return null;
//        ListNode1 fast = head;
//        ListNode1 slow = head;
//        ListNode1 previous = null;
//
//        while (fast != null && fast.next != null) {
//            previous = slow;
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        previous.next=slow.next;
//        return head;
//    }

//    4.1:-> using stack
//    public boolean isPalindrome(ListNode1 head) {
//        Stack<Integer> values = new Stack<>();
//        ListNode1 current = head;
//        while (current != null) {
//            values.push(current.val);
//            current = current.next;
//        }
//
//        current = head;
//        while (current != null) {
//            if (current.val != values.peek()) {
//                return false;
//            }
//            values.pop();
//            current = current.next;
//        }
//        return true;
//    }

////    4.2
//    public boolean isPalindrome(ListNode1 head) {
//        if (head == null || head.next == null) return true;
//        ListNode1 slow = head;
//        ListNode1 fast = head;
//        while (fast.next != null && fast.next.next != null) {
//            slow = slow.next;
//            fast = fast.next.next;
//        }
//        ListNode1 secondHead = reverseList(slow.next);
//        ListNode1 first = head;
//        ListNode1 second = secondHead;
//        while (second != null) {
//            if (first.val != second.val) {
//                slow.next = reverseList(secondHead);
//                return false;
//            }
//            first = first.next;
//            second = second.next;
//        }
//        slow.next = reverseList(secondHead);
//        return true;
//    }

    /// /5.1:- Broute Force Approach
//    public ListNode1 getIntersectionNode(ListNode1 headA, ListNode1 headB) {
//        ListNode1 first = headA;
//        while (first != null) {
//            ListNode1 second = headB;
//            while (second != null) {
//                if (first == second) {
//                    return first;
//                }
//                second = second.next;
//            }
//
//            first = first.next;
//        }
//        return null;
//    }

    /// /    5.2:- Better Approach
//    public ListNode1 getIntersectionNode(ListNode1 headA, ListNode1 headB) {
//        HashSet<ListNode1> visited = new HashSet<>();
//        ListNode1 first = headA;
//        while (first != null) {
//            visited.add(first);
//            first = first.next;
//        }
//        ListNode1 second = headB;
//        while (second != null) {
//            if (visited.contains(second)) {
//                return second;
//            }
//            second = second.next;
//        }
//        return null;
//    }


////    5.3:- Optimal Approach
//    public ListNode1 getIntersectionNode(ListNode1 headA, ListNode1 headB) {
//        ListNode1 first = headA;
//        ListNode1 second = headB;
//        while (first != second) {
//            first = (first == null) ? headB : first.next;
//            second = (second == null) ? headA : second.next;
//        }
//        return first;
//    }
}


public class FAQs_Medium {

    static ListNode1 buildList(int[] values) {
        ListNode1 dummy = new ListNode1(0);
        ListNode1 tail = dummy;

        for (int value : values) {
            tail.next = new ListNode1(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    static void printList(ListNode1 head) {
        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" ");
            }
            head = head.next;
        }
        System.out.println();
    }

    static void appendShared(ListNode1 head, ListNode1 shared) {
        ListNode1 tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = shared;
    }

    public static void main(String[] args) {
//// 1.       Add One to a Number Represented by a Linked List
//        int[] digits = {1, 5, 9};
//        ListNode1 head = buildList(digits);
//
//        Solution2 solution2 = new Solution2();
//        ListNode1 answer = solution2.addOne(head);
//
//        printList(answer);

////        2.Find Middle of Linked List
//        int[] values = {1, 2, 3, 4, 5, 6};
//        ListNode1 head = buildList(values);
//
//        Solution2 sol = new Solution2();
//        System.out.println(sol.findMiddle(head));

//        //    3.Delete the Middle Node of a Linked List
//        int[] arr = {1, 3, 4, 7, 1, 2};
//        ListNode1 head = buildList(arr);
//        Solution2 sol = new Solution2();
//        head = sol.deleteMiddle(head);
//        printList(head);

////        4.Check If a Linked List Is a Palindrome
//        int[] arr = {1, 2, 2, 1};
//        ListNode1 head = buildList(arr);
//        Solution2 sol = new Solution2();
//        System.out.print(sol.isPalindrome(head));

////        5. Find the Intersection Point of Two Linked Lists
//        ListNode1 headA = buildList(new int[]{4, 1});
//        ListNode1 headB = buildList(new int[]{5, 6, 1});
//        ListNode1 shared = buildList(new int[]{8, 4, 5});
//        appendShared(headA, shared);
//        appendShared(headB, shared);
//        Solution2 solution = new Solution2();
//        ListNode1 answer = solution.getIntersectionNode(headA, headB);
//        System.out.println(answer == null ? -1 : answer.val);

//        6.Detect a Cycle in a Linked List: Floyd's Algorithm

//        for this question notes dekhe

//        7.Find the Starting Node of a Cycle in a Linked List

//        for this question notes dekhe(important)

//        8.Find the Length of a Cycle in a Linked List

//        for this question notes dekhe

    }
}

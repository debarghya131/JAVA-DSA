import java.util.*;

public class SinglyLinkedListProblems {
    // Node structure, traversal, reverse, middle node, cycle detection.
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insertAtHead(Node head, int value) {
        Node node = new Node(value);
        node.next = head;
        return node;
    }

    public static Node insertAtTail(Node head, int value) {
        Node node = new Node(value);
        if (head == null) return node;
        Node current = head;
        while (current.next != null) current = current.next;
        current.next = node;
        return head;
    }

    public static Node deleteValue(Node head, int value) {
        if (head == null) return null;
        if (head.data == value) return head.next;
        Node current = head;
        while (current.next != null && current.next.data != value) current = current.next;
        if (current.next != null) current.next = current.next.next;
        return head;
    }

    public static Node nthFromEnd(Node head, int n) {
        Node fast = head, slow = head;
        for (int i = 0; i < n && fast != null; i++) fast = fast.next;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        return slow;
    }

    public static Node reverse(Node head) {
        Node prev = null, current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    public static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static List<Integer> toList(Node head) {
        List<Integer> result = new ArrayList<>();
        for (Node current = head; current != null; current = current.next) result.add(current.data);
        return result;
    }
}

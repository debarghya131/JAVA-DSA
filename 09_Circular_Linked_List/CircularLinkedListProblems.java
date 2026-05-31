import java.util.*;

public class CircularLinkedListProblems {
    // Circular traversal, insertion, deletion.
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insertEnd(Node head, int value) {
        Node node = new Node(value);
        if (head == null) {
            node.next = node;
            return node;
        }
        Node tail = head;
        while (tail.next != head) tail = tail.next;
        tail.next = node;
        node.next = head;
        return head;
    }

    public static Node insertBeginning(Node head, int value) {
        Node node = new Node(value);
        if (head == null) {
            node.next = node;
            return node;
        }
        Node tail = head;
        while (tail.next != head) tail = tail.next;
        tail.next = node;
        node.next = head;
        return node;
    }

    public static boolean search(Node head, int value) {
        if (head == null) return false;
        Node current = head;
        do {
            if (current.data == value) return true;
            current = current.next;
        } while (current != head);
        return false;
    }

    public static int length(Node head) {
        if (head == null) return 0;
        int count = 0;
        Node current = head;
        do {
            count++;
            current = current.next;
        } while (current != head);
        return count;
    }

    public static Node deleteKey(Node head, int key) {
        if (head == null) return null;
        Node current = head, prev = null;
        do {
            if (current.data == key) {
                if (current == head && current.next == head) return null;
                if (current == head) {
                    Node tail = head;
                    while (tail.next != head) tail = tail.next;
                    head = head.next;
                    tail.next = head;
                } else {
                    prev.next = current.next;
                }
                return head;
            }
            prev = current;
            current = current.next;
        } while (current != head);
        return head;
    }

    public static List<Integer> toList(Node head) {
        List<Integer> result = new ArrayList<>();
        if (head == null) return result;
        Node current = head;
        do {
            result.add(current.data);
            current = current.next;
        } while (current != head);
        return result;
    }
}

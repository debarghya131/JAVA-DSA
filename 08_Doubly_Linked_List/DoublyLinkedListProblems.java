import java.util.*;

public class DoublyLinkedListProblems {
    // Insertion, deletion, traversal for a doubly linked list.
    public static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node insertAfter(Node head, Node target, int value) {
        Node node = new Node(value);
        if (head == null) return node;
        if (target == null) {
            node.next = head;
            head.prev = node;
            return node;
        }
        node.next = target.next;
        node.prev = target;
        if (target.next != null) target.next.prev = node;
        target.next = node;
        return head;
    }

    public static Node insertAtHead(Node head, int value) {
        Node node = new Node(value);
        node.next = head;
        if (head != null) head.prev = node;
        return node;
    }

    public static Node deleteNode(Node head, Node target) {
        if (head == null || target == null) return head;
        if (target.prev != null) target.prev.next = target.next;
        else head = target.next;
        if (target.next != null) target.next.prev = target.prev;
        return head;
    }

    public static List<Integer> toList(Node head) {
        List<Integer> result = new ArrayList<>();
        for (Node current = head; current != null; current = current.next) result.add(current.data);
        return result;
    }

    public static List<Integer> toReverseList(Node head) {
        List<Integer> result = new ArrayList<>();
        if (head == null) return result;
        Node tail = head;
        while (tail.next != null) tail = tail.next;
        for (Node current = tail; current != null; current = current.prev) result.add(current.data);
        return result;
    }
}

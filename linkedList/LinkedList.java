package linkedList;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value) {
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;

    }

    public Node getHead() {
        return head;
    };

    public Node getTail() {
        return tail;
    }

    public int getLength() {
        return length;
    }

}

package h2;

public class SimpleList {

	    Node head;

	    public SimpleList() {
	        head = null;
	    }

	    public void append(int newValue) {
	        Node newNode = new Node(newValue);
	        if (head == null) {
	            head = newNode;
	            return;
	        }
	        Node p = head;
	        while (p.next != null)
	            p = p.next;
	        p.next = newNode;
	    }

	    public Node getFirst() {
	        return head;
	    }

	    public Node getLast() {
	        if (head == null)
	            return null;
	        Node p = head;
	        while (p.next != null)
	            p = p.next;
	        return p;
	    }

	    public Node findFirst(int value) {
	        Node p = head;
	        while (p != null) {
	            if (p.value == value)
	                return p;
	            p = p.next;
	        }
	        return null;
	    }

	    public boolean insertAfter(int preValue, int newValue) {
	        Node p = head;
	        while (p != null) {
	            if (p.value == preValue) {
	                Node newNode = new Node(newValue);
	                newNode.next = p.next;
	                p.next = newNode;
	                return true;
	            }
	            p = p.next;
	        }
	        return false;
	    }

	    public boolean delete(int value) {
	        if (head == null)
	            return false;
	        if (head.value == value) {
	            head = head.next;
	            return true;
	        }
	        Node p = head;
	        while (p.next != null) {
	            if (p.next.value == value) {
	                p.next = p.next.next;
	                return true;
	            }
	            p = p.next;
	        }
	        return false;
	    }

	    public String toString() {
	        StringBuilder sb = new StringBuilder();
	        Node p = head;
	        while (p != null) {
	            sb.append(p.value);
	            if (p.next != null) sb.append(", ");
	            p = p.next;
	        }
	        return sb.toString();
	    }
	}



package LinkedList;

class Node{
	int val;
	Node next;
	
	Node(int val){
		this.val = val;
		this.next = null;
	}
}

public class Traversal {
	
	public static void main(String[] args) {
		Node l1 = new Node(5);
		Node l2 = new Node(10);
		Node l3 = new Node(15);
		
		l1.next = l2;
		l2.next = l3;
		l3.next = null;
		
		Node l0 = new Node(0);
		
		printLinkedListElements(l1);
		insertNodeAtBegining(l0,l1);
		System.out.println("After inserting a new element in begining: ");
		printLinkedListElements(l0);
		
		
		Node l4 = new Node(20);
		insertNodeAtLast(l4,l0);
		System.out.println("After inserting a new element in End: ");
		printLinkedListElements(l0);
	}

	private static void insertNodeAtLast(Node l4, Node head) {
		// TODO Auto-generated method stub
		Node temp = head;
		while(temp.next != null) {
			temp = temp.next;
		}
		temp.next = l4;
		
	}

	private static void insertNodeAtBegining(Node l0, Node head) {
		// TODO Auto-generated method stub
		
		l0.next = head;
		head = l0;
		
	}

	public static void printLinkedListElements(Node l1) {
		// TODO Auto-generated method stub
		
		Node temp = l1;
		while(temp != null) {
			System.out.print(temp.val+"->");
			temp = temp.next;
		}
		System.out.print("null");
		
	}

}

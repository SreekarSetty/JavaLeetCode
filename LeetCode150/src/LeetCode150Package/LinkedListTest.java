package LeetCode150Package;

class Node{
	 int val;
	Node next;
	
	Node(int val){
		this.val = val;
		this.next = null;
	}
}

public class LinkedListTest {
	
	public void printLinkedList(Node n1) {
		Node head = n1;
		while(head != null) {
			System.out.print(head.val+"->");
			head = head.next;
		}
		System.out.print("null");
	}

	public static void main(String[]args) {
		Node n1 = new Node(5);
		n1.next = new Node(10);
		n1.next.next = new Node(15);
		n1.next.next.next = new Node(20);
		
		LinkedListTest obj1 = new LinkedListTest();
		obj1.printLinkedList(n1);
		
	}
}

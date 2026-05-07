package LinkedList;

public class MergeTwoLists {
	
	public static void main(String[] args) {
		Node l1 = new Node(5);
		Node l2 = new Node(10);
		Node l3 = new Node(15);
		
		l1.next = l2;
		l2.next = l3;
		l3.next = null;
		
		Node l4 = new Node(1);
		Node l5 = new Node(6);
		Node l6 = new Node(11);
		
		l4.next = l5;
		l5.next = l6;
		l6.next = null;
		
		Node result = merge2LL(l1,l4);
		Traversal.printLinkedListElements(result);
	}

	private static Node merge2LL(Node l1, Node l4) {
		// TODO Auto-generated method stub
		Node result = new Node(0);
		Node temp = result;
		
		while(l1.next!=null||l4.next!=null) {
			if(l1.val <= l4.val) {
				temp.next = l1;
				l1 = l1.next;
			}else {
				temp.next = l4;
				l4 = l4.next;
			}
			
			temp = temp.next;
		}
		
		while(l1.next !=null) {
			temp.next = l1;
		}
		while(l4.next !=null) {
			temp.next = l4;
		}
		return result.next;
		
	}

}

package TwoPointer;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class Merge2LinkedLists {
	
	
	public void printListNodes(ListNode head) {
		ListNode temp = head;
		
		while(temp != null) {
			System.out.print(temp.val+"->");
			temp = temp.next;
		}
		
		System.out.print("Null");
		
	}
	
	public static void main(String[] args) {
		ListNode l1 = new ListNode(5);
		l1.next = new ListNode(10);
		l1.next.next = new ListNode(20);
		l1.next.next.next = new ListNode(30);
		
		Merge2LinkedLists obj = new Merge2LinkedLists();
		
		obj.printListNodes(l1);
	}
	
	

}

package stack;


public class LinkedStack implements StackInterface{
	
	private Node head;
	private int size;
	
	public LinkedStack() {
		head = null;
		size = 0;
	}
	
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		if (head == null) return true;
		else return false;
	}

	@Override
	public void push(Object obj) {
		// TODO Auto-generated method stub
		Node n = new Node(obj, head);
		head = n;
		size++;
	}

	@Override
	public Object pop() {
		// TODO Auto-generated method stub
		Object temp;
		if(isEmpty()) {
			System.out.println("Stzck is Empty!");
			return -1;
		}
		temp = head.getData();
		head = head.getNext();
		size--;
		return temp;
	}

	@Override
	public Object top() {
		// TODO Auto-generated method stub
		if(isEmpty()) {
			System.out.println("Stzck is Empty!");
		}
		return head.getData();
	}

}

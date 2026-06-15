package stack;

public class ArrayStack implements StackInterface{
	
	
	public static final int CAPACITY = 1000; // default capacity of the stack.
	private int capacity; // maximum capacity of the stack.
	private Object S[]; //S holds the element of the stack.
	private int top = -1; // the top element of the stack.
	
	public ArrayStack() {
		this(CAPACITY);
	}
	
	public ArrayStack(int cap) {
		capacity = cap;
		S = new Object[capacity];
	}
	
	@Override
	public int size() {
		// TODO Auto-generated method stub
		return (top+1);
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return (top<0);
	}

	@Override
	public void push(Object obj) {
		// TODO Auto-generated method stub
		if(size() == capacity) {
			System.out.println("Stack overflow!!");
		}
		S[++top] = obj;
	}

	@Override
	public Object pop() {
		// TODO Auto-generated method stub
		if(isEmpty()) {
			System.out.println("Stzck is Empty!");
		}
		
		Object elem;
		elem = S[top];
		S[top--] = null; // Dereference S[top] and decrement top.
		return elem;
	}

	@Override
	public Object top() {
		// TODO Auto-generated method stub
		if(isEmpty()) {
			System.out.println("Stzck is Empty!");
		}
		
		return S[top];
	}
}

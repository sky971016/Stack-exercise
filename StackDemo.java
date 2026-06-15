package stack;

public class StackDemo {
	public static Object add(int a, int b) {
		ArrayStack op = new ArrayStack();
		op.push(a);
		op.push(b);
		Object temp1 = op.pop();
		Object temp2 = op.pop();
		op.push((int)temp1+(int)temp2);
		return op.pop();
	}
	
	@SuppressWarnings("removal")
	public static void main(String[] args) {
		StackInterface [] stacks = new StackInterface[2];
		stacks[0] = new ArrayStack();
		stacks[1] = new LinkedStack();
		
		for(int i = 0; i < 10; i++) {
			stacks[0].push(new Integer(i));
			stacks[1].push(new Integer(i));
		}
		for(int i = 0; i < 10; i++) {
			Object o1 = stacks[0].pop();
			Object o2 = stacks[1].pop();
			System.out.println((Integer)o1 + " == " + (Integer)o2);
		}
		
		System.out.println(add(2,18));
	}
}

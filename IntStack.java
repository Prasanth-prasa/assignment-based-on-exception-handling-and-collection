package assignment4;

import java.util.Scanner;
import java.util.Stack;

public class IntStack {
	
	Stack<Integer> stack;
	
	public IntStack() {
		stack = new Stack<>();
	}
	
	public void pushelement(int element) {
		stack.push(element);
		System.out.println(element+ "pushed onto stack.");
	}
	
	public void popelement() {
		if(!stack.isEmpty()) {
			int removed = stack.pop();
			System.out.println("popped element:"+removed);
		}else {
			System.out.println("stack is empty! cannot pop");
		}
	}
	
	public void checkempty() {
		if(stack.isEmpty()) {
			System.out.println("stack is empty.");
		}else {
			System.out.println("stack is not empty");
		}
	}
	
	public static void main(String[] args) {
		IntStack stack = new IntStack();
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("enter method");
			System.out.println("1.push element into the stack");
			System.out.println("2.pop the element from the stack");
			System.out.println("3.check whether the stack is empty");
			System.out.println("4.exit....");
			
			System.out.println("enter the choice:");
			int choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("enter integer to push");
				int num = sc.nextInt();
				stack.pushelement(num);
				break;
				
			case 2:
				stack.popelement();
				break;
			case 3:
				stack.checkempty();
				break;
			case 4:
				System.out.println("exiting from the stack...");
				default:
					System.out.println("invalid choice. please enter correct choice");
			}
		}
	}

}

//output:
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	1
//	enter integer to push
//	2
//	2pushed onto stack.
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	1
//	enter integer to push
//	3
//	3pushed onto stack.
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	1
//	enter integer to push
//	4
//	4pushed onto stack.
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	1
//	enter integer to push
//	5
//	5pushed onto stack.
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	popped element:5
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	popped element:4
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	3
//	stack is not empty
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	popped element:3
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	popped element:2
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	stack is empty! cannot pop
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	2
//	stack is empty! cannot pop
//	enter method
//	1.push element into the stack
//	2.pop the element from the stack
//	3.check whether the stack is empty
//	4.exit....
//	enter the choice:
//	3
//	stack is empty.


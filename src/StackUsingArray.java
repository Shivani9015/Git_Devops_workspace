
public class StackUsingArray {
	private int data[];
	private int top;
	
	public StackUsingArray() {
		data=new int[10];
		top=-1;//as top iused to be empty at begining
	}
	
    public boolean IsEmpty() {//to check whether 
    	if(top == -1)
    		return true;
    	else
    		return false;
    }
    public int size() {//to check size of the stack
    	return top+1;
    	
    }
    public int top()throws StackEmptyException{
    	if(size()==0) {
    		//stack is empty so throw StackEmptyException
    		StackEmptyException e= new StackEmptyException();
    		throw e;
    	}
    	return data[top];
    }
    public void push(int elem) throws StackFullException {
    	if(size()==data.length)
    	{
    		StackFullException e= new StackFullException();
    		throw e;
    	}
    	else {
    	top++;
    	data[top]=elem;
    	
    }
    }
    public int pop() {
    	int temp=data[top];
    	top--;
    	return temp;
    }
    
}

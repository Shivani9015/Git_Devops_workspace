
public class StackUse {
 public static void main(String...args)throws StackFullException{
  StackUsingArray Stack= new StackUsingArray();
  for(int i=0; i<=5; i++) {
	 Stack.push(i);
 }
  while(!Stack.IsEmpty()) {
	 try {
		 System.out.println(Stack.pop());
	 }//catch(StackEmptyException e){
		 //never reach here
	 finally {
		 System.out.println("hey its working");
	 }
 }
}
}

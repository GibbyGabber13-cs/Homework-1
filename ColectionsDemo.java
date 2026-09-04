import java.util.*;
public class ColectionsDemo{
   public static Stack<String> deleteFromStack(Stack<String> stack1, String target){
      Stack<String> stack2 = new Stack<>();
      while(!stack1.peek().equals(target)){
         stack2.add(stack1.pop());
      }
      stack1.pop();
      while(!stack2.empty()){
         stack1.add(stack2.pop());
      }
      return stack1;
   }
   
	public static void main(String[] args){
		//the operations made in this program is based off of a old family joke of that both me and my cousins would be happy to traid my brother for there sister.
		System.out.println("Linked List:");
		LinkedList<String> family = new LinkedList<String>();
		family.add("Gibson");
		family.add("Byrun");
		family.add("Brenda");
		family.add("Matt");
		family.add("Bubba");
		System.out.println(family);
		family.add("maxine");
		System.out.println(family);
		family.remove(1);
		System.out.println(family);
		System.out.println("stack:");
      Stack<String> Cousins = new Stack<>();
      Cousins.push("Nicholas");
      Cousins.push("Charles");
      Cousins.push("Maxine");
      Cousins.push("Scott");
      Cousins.push("Michole");
      System.out.println(Cousins);
      Cousins = deleteFromStack(Cousins,"Maxine");
      System.out.println(Cousins);
      Cousins.push("Byrun");
      System.out.println(Cousins);
      System.out.println("Queue:");
      Queue<String> familyFinal = new ArrayDeque<>();
      for(int i = 0; i < family.size(); i++){
         familyFinal.add(family.get(i));
      }
      System.out.println(familyFinal);
      familyFinal.remove("maxine");
      System.out.println(familyFinal);
      familyFinal.add(Cousins.peek());
      System.out.println(familyFinal);
	}
}

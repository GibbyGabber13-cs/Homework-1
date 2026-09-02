import java.util.*;
public class ColectionsDemo{
	public static void main(String[] args){
		//the operations made in this program is based off of a old family gag of that both me and my cousins would be happy to traid my brother for there sister.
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
		
	}
}

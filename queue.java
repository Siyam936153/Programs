import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;
public class Main
{
	public static void main(String[] args) {
	    	System.out.println("1.Create a Queue and add 5 elements");
	    Queue<String> queue=new LinkedList<>();
	    queue.add("Arun");
	    queue.add("Rahul");
	    queue.add("Priya");
	    queue.add("Kumar");
	    queue.add("Vijay");
		System.out.println(queue);
		
		System.out.println("2. Print all elements");
		for(String name:queue){
		System.out.println(name);
		}
		
		System.out.println("3. Add an element");
		queue.add("Ajay");
		System.out.println(queue);
		
		System.out.println("4. Add an element using offer()");
		queue.offer("Ravi");
		System.out.println(queue);
		
		System.out.println("5. Get the first element");
		System.out.println(queue.peek());
		
		System.out.println("6.Remove the first element");
		queue.remove();
		System.out.println(queue);
		
		System.out.println("7.Remove an element using poll()");
		queue.poll();
		System.out.println(queue);
		
		System.out.println("8. Find the size of Queue");
		System.out.println(queue.size());
		
		System.out.println("9. Check whether an element exists");
		System.out.println(queue.contains("Rahul"));
		
		System.out.println("10. Check whether Queue is empty");
		if(queue.isEmpty()){
		    System.out.println("Empty");
		}else{
		    System.out.println("Not Empty");
		}
		
		System.out.println("11.Remove a particular element");
		queue.remove("Priya");
		System.out.println(queue);

System.out.println("12.Print the first element using element()");
System.out.println(queue.element());

System.out.println("13.Convert Queue into ArrayList");
ArrayList<String> arr=new ArrayList<>(queue);
System.out.println(arr);

System.out.println("14.Create another Queue");
Queue<String> queue1=new LinkedList<>();
queue1.add("Siya");
queue1.add("Sanjay");
queue1.add("Karthik");
System.out.println(queue1);

System.out.println("15.Add all elements of the second Queue to the first Queue");
queue.addAll(queue1);
System.out.println(queue);

System.out.println("16.Check whether all elements exist");
System.out.println(queue.containsAll(queue1));

System.out.println("17.Remove all elements of the second Queue from thefirst Queue");
	queue.removeAll(queue1);
	System.out.println(queue);
	
	System.out.println("18.Retain common elements");
	queue.retainAll(queue1);
	System.out.println(queue);
	
	System.out.println("19. Clear all elements");
	queue.clear();
	System.out.println(queue);
	}
}

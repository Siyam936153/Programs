import java.util.TreeSet;
import java.util.ArrayList;
public class Main
{
	public static void main(String[] args) {
	    	System.out.println("1.Create a TreeSet and add 5 student names");
	    TreeSet<String> set=new TreeSet<>();
	    set.add("Vijay");
	    set.add("Arun");
	    set.add("Rahul");
	    set.add("Priya");
	    set.add("kumar");
		System.out.println("2.Print all elements");
		System.out.println(set);
			
		System.out.println("3.Add a duplicate element");
			System.out.println(set.add("Arun"));
					
		System.out.println("4.Check whether an element exists");
			System.out.println(set.contains("Arun"));
						
		System.out.println("5.Remove an element");
			set.remove("Priya");
			System.out.println(set);
								
		System.out.println("6.Find the size");
		System.out.println(set.size());
		
		System.out.println("7.Check whether TreeSet is empty");
		if(set.isEmpty()){
		System.out.println("Tree is empty");
		}else{
		    System.out.println("Tree is not empty");
		}
		
		System.out.println("8.Print the first element");
		System.out.println(set.first());
		
		System.out.println("9.Print the last element");
		System.out.println(set.last());
		
		System.out.println("10.Print elements in descending order");
		System.out.println(set.descendingSet());
		
		System.out.println("11.Remove the first element");
		set.pollFirst();
		System.out.println(set);
		
		System.out.println("12.Remove the last element");
		set.pollLast();
		System.out.println(set);
		
		System.out.println("13.Find elements smaller than a particular element");
		System.out.println(set.headSet("Rahul"));
		
		System.out.println("14.Find elements greater than or equal to a particular element");
		System.out.println(set.tailSet("Rahul"));
		
		System.out.println("15.Find elements between two values");
		System.out.println(set.subSet("Kumar","Vijay"));
		
		System.out.println("16.Create another TreeSet");
		TreeSet<String> set2=new TreeSet<>();
		set2.add("Ajay");
		set2.add("Divya");
		set2.add("Ravi");
		System.out.println(set2);
		
 		System.out.println("17. Add all elements of the second TreeSet to the first");
 		set.addAll(set2);
 		System.out.println(set);
 		
 		System.out.println("18.Remove all elements of the second TreeSet from the first");
 		set.removeAll(set2);
 		System.out.println(set);
 		
 		System.out.println("19.Retain only common elements between two TreeSets");
 		set.retainAll(set2);
		System.out.println(set);
		
		System.out.println("20.Convert TreeSet into ArrayList");
		ArrayList<String> list=new ArrayList<>(set);
		System.out.println(list);
		
		System.out.println("21.Clear the TreeSet and check whether it is empty");
		set.clear();
		if(set.isEmpty()){
		System.out.println("tree is empty");
		}else{
		    System.out.println("not empty");
		}
		
 	}
}

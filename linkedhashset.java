import java.util.LinkedHashSet;
import java.util.Iterator;
import java.util.ArrayList;
public class Main
{
	public static void main(String[] args) {
	    System.out.println("1.Create an empty LinkedHashSet<Integer>.");
	    LinkedHashSet<Integer> h=new LinkedHashSet<>();
	    
		System.out.println("2.Add 5 employee ID numbers to the LinkedHashSet.");
		h.add(123);
		h.add(102);
		h.add(103);
		h.add(104);
		h.add(105);
		System.out.println(h);
		
		System.out.println("3.Add a duplicate employee ID and check whether it gets added.");
		h.add(103);
		System.out.println(h);
		
		System.out.println("4.Add another employee ID at the end.");
		h.add(106);
		System.out.println(h);
		
		System.out.println("5.Check whether employee ID 102 exists in the set.");
		if(h.contains(102)){
		    System.out.println("exists");
		}else{
		System.out.println("not exists");
		}
		
		System.out.println("6.Find and print the size of the LinkedHashSet.");
		System.out.println(h.size());
		
		System.out.println("7.Remove employee ID 103.");
		System.out.println("Before remove element: "+h);
		h.remove(103);
		System.out.println("After remove element: "+h);
		
		System.out.println("8.Print all employee IDs using an enhanced for loop.");
		for(Integer i:h){
		    System.out.println(i);
		}
System.out.println("9.Check whether the LinkedHashSet is empty.");
		if(h.isEmpty()){
		    System.out.println("NO element");
		}else{
		    System.out.println("Have element");
		}

System.out.println("10.Print the first inserted employee ID and last inserted employee id");
Iterator<Integer> it=h.iterator();
System.out.println("first element: "+it.next());
int last=0;
for(Integer i:h){
    last=i;
    }
    System.out.print("last element: "+last);

System.out.println("11.Create another LinkedHashSet containing 3 employee IDs.");
LinkedHashSet<Integer> h1=new LinkedHashSet<>();
h1.add(102);
h1.add(107);
h1.add(108);
System.out.println("12.Add all elements of the second LinkedHashSet to the first using addAll().");
h.addAll(h1);
System.out.println(h);

System.out.println("13.Check whether the first LinkedHashSet contains all elements of the second using containsAll().");
System.out.println(h.containsAll(h1));

System.out.println("14.Remove all elements of the second LinkedHashSet from the first using removeAll().");
h.removeAll(h1);
System.out.println(h);

System.out.println("15.Retain only common elements between both sets using retainAll().");
    h.retainAll(h1);
    System.out.println(h);
    
    System.out.println("16.Convert LinkedHashSet into ArrayList");
    ArrayList<Integer> list=new ArrayList<>(h);
    System.out.println("ArrayList:"+list);
    
    System.out.println("17.Clear the second LinkedHashSet");
    h1.clear();
    System.out.println("h1: "+h1);
    
    System.out.println("18.Check whether the second LinkedHashSet is empty");
    if (h1.isEmpty()) {
    System.out.println("Second set is empty");
} else {
    System.out.println("Second set is not empty");
}
    
	}
}

import java.util.HashMap;
import java.util.Map;
public class Main
{
	public static void main(String[] args) {
		System.out.println("1.Create an empty HashMap.");
		HashMap<Integer,String> hm=new HashMap<>();
		
		System.out.println("2.Add 5 student roll numbers and names.");
		hm.put(101,"Arun");
		hm.put(102,"Bala");
		hm.put(103,"Charu");
		hm.put(104,"varun");
		hm.put(105,"kamal");
		
		System.out.println("3.Print all key-value pairs using entrySet().");
		for(Map.Entry<Integer,String> entry:hm.entrySet()){
		    System.out.println("Key: "+entry.getKey()+",Value: "+entry.getValue());
		}
		
		System.out.println("4.Print only the keys using keySet().");
		for(Map.Entry<Integer,String> entry:hm.entrySet()){
		    System.out.println("Key: "+entry.getKey());
		}
		
		System.out.println("5.Print only the values using values().");
		for(Map.Entry<Integer,String> entry:hm.entrySet()){
		System.out.println("Values: "+entry.getValue());
	}

System.out.println("6.Get the name of student with roll number 102.");
System.out.println(hm.get(102));

System.out.println("7.Check whether roll number 103 exists");
if(hm.containsKey(103)){
    System.out.println("exists");
}else{
    System.out.println("Not exists");
}

System.out.println("8.Check whether \"Arun\" exists");
if(hm.containsValue("Arun")){
    System.out.println("exists");
}else{
    System.out.println("Not exists");
}

System.out.println("9.Update the name at key 104 to \"Ajay\"");
hm.put(104,"Ajay");
    System.out.println(hm);

System.out.println("10.Remove the entry with key 105");
hm.remove(105);
    System.out.println(hm);
    
    System.out.println("11.Find the size of the HashMap");
    System.out.println(hm.size());
    
    System.out.println("12.Create a second HashMap and add 3 students");
    HashMap<Integer,String> hm1=new HashMap<>();
    hm1.put(106,"vijay");
    hm1.put(107,"yash");
    hm1.put(108,"yaal");
    System.out.println(hm1);
    
      System.out.println("13.Merge both HashMaps using putAll()");
    hm.putAll(hm1);
    System.out.println(hm);
    
    System.out.println("14.Check whether the HashMap is empty");
    if(hm.isEmpty()){
    System.out.println("empty");
    }else{
    System.out.println("not empty");
    }
    
    System.out.println("15.Clear the HashMap and check whether it is empty");
    hm.clear();
    if(hm.isEmpty()){
    System.out.println("empty");
    }else{
    System.out.println("not empty");
    }

}

}

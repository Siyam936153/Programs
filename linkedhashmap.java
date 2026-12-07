import java.util.LinkedHashMap;
import java.util.Map;
public class Main
{
	public static void main(String[] args) {
		System.out.println("1.Create a LinkedHashMap and add 5 student details");
		LinkedHashMap<Integer,String> map=new LinkedHashMap<>();
		map.put(101, "Arun");
        map.put(102, "Rahul");
        map.put(103, "Priya");
        map.put(104, "Kumar");
        map.put(105, "Vijay");
        System.out.println(map);
        
        System.out.println("2.Print all key-value pairs");
        for(Map.Entry<Integer,String> entry: map.entrySet()){
            System.out.println(entry.getKey()+"="+entry.getValue());
        }
        
        System.out.println("3.Print only keys");
        for(Integer key:map.keySet()){
            System.out.println(key);
        }
        
        System.out.println("4.Print only values.");
        for(String val:map. values()){
            System.out.println(val);
        }
        
        System.out.println("5.Get the employee name using ID 102.");
        System.out.println(map.get(102));
        
        System.out.println("6.Check whether ID 103 exists");
        System.out.println(map.containsKey(103));
        
        System.out.println("7. Check whether Arun exists");
        System.out.println(map.containsValue("Arun"));
        
        System.out.println("8.Update employee name at ID 104");
        System.out.println("before update: "+map);
        map.put(104,"Ajay");
        System.out.println("After update: "+map);
        
        System.out.println("9. Remove employee ID 105");
        System.out.println("before remove:"+map);
        map.remove(105);
        System.out.println("After remove:"+map);
        
        System.out.println("10.Find size");
        System.out.println(map.size());
        
        System.out.println("11.Print first inserted employee");
        Integer first=map.keySet().iterator().next();
        System.out.print(first+"+"+map.get(first));
        
        System.out.println("12.Print last inserted employee");
        Integer last=0;
        for(Integer key:map.keySet()){
            last=key;
        }
        System.out.println(last+"="+map.get(last));
        
        System.out.println("13.Create another LinkedHashMap");
        LinkedHashMap<Integer,String> map2=new LinkedHashMap<>();
        map2.put(106,"Ravi");
        map2.put(107,"Sanjay");
        map2.put(108,"Divya");
        System.out.println(map2);
        
        System.out.println("14.Merge both maps");
        map.putAll(map2);
        System.out.println(map);
        
        System.out.println("15. Check whether map is empty");
        System.out.println(map.isEmpty());
        
        System.out.println("16.Get default value");
        System.out.println(map.getOrDefault(110,"Not Found"));
        
        System.out.println("17.Insert only if key is absent");
        map.putIfAbsent(109,"Karthi");
        System.out.println(map);
        
        System.out.println("18.Remove using both key and value");
        map.remove(101,"Arun");
        System.out.println(map);
        
        System.out.println("19.Clear the map");
        map.clear();
        System.out.println(map);
        
        System.out.println("20 check after clear");
        if(map.isEmpty()){
            System.out.println("map is empty");
        }else{
            System.out.println("not empty");
        }
        
	}
	
}

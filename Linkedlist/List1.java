package Linkedlist;
import java.util.LinkedHashMap;
import java.util.Map;
public class List1 {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> s=new LinkedHashMap<>();
		s.put(530,"Ankitha");
		s.put(551,"Naveen");
		s.put(528,"Maha");
		s.put(523,"Krish");
		System.out.println(s.containsKey(551));
		System.out.println(s.containsValue("Naveen"));
		System.out.println(s.size());
		s.remove(523);
		System.out.println(s);
		System.out.println(s.isEmpty());
		s.clear();
		System.out.println(s);
	}
}
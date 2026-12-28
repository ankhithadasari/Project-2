package Linkedlist;
import java.util.LinkedHashMap;
public class List2 {
	public static void main(String[] args) {
		LinkedHashMap<Integer,String> student=new LinkedHashMap<>();
		student.put(530,"Ankitha");
		student.put(551,"Naveen");
		student.put(528,"Maha");
		student.put(523,"Krish");
		Object[] keys=student.keySet().toArray();
		for(int i=0;i<keys.length;i++) {
			Integer key=(Integer)keys[i];
			String value=student.get(key);
			System.out.println("Id " + key + " Name " +value);
		}
	}
}

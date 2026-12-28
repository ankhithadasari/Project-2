package Linkedlist;
import java.util.*;
public class List{
public static void main(String[] args) {
TreeSet<Integer> marks=new TreeSet<>();
marks.add(10);
marks.add(20);
marks.add(40);
marks.add(60);
marks.add(80);
marks.add(90);
marks.first();
System.out.println(marks);
marks.last();
System.out.println(marks);
marks.higher(60);
System.out.println(marks);
marks.lower(80);
System.out.println(marks);
}
}

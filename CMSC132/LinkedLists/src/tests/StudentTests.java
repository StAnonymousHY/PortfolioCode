package tests;

import static org.junit.Assert.*;
import java.util.*;
import org.junit.Test;
import listClasses.*;

public class StudentTests {

	public <T> String stringList(BasicLinkedList<T> BL) {
		String answer = "";
		for(T var : BL)
			answer+=var+" ";
		return answer;
	}

	@Test
	public void testBLAddToEnd() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToEnd(1);
		BL.addToEnd(10);
		BL.addToEnd(2);
		BL.addToEnd(1);
		answer+=stringList(BL);
		answer+="Size: " + BL.getSize();
		assertTrue(answer.equals("1 10 2 1 Size: 4"));
	}

	@Test
	public void testBLAddToFront() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		answer+=stringList(BL);
		answer+="Size: " + BL.getSize();
		assertTrue(answer.equals("1 2 10 1 Size: 4"));
	}
	
	@Test
	public void testBLRemove() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		Comparator<Integer> compare = (Integer o1, Integer o2) -> o1-o2;
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		answer+="Before remove: " + stringList(BL) + "Size: " + BL.getSize() + "\n";
		BL.remove(1, compare);
		answer+="After remove: " + stringList(BL) + "Size: " + BL.getSize();
		assertTrue(answer.equals("Before remove: 1 2 10 1 Size: 4\nAfter remove: 2 10 Size: 2"));
	}
	
	@Test
	public void testBLRetrieveFront() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		answer+="Before remove: " + stringList(BL) + "Size: " + BL.getSize() + "\n";
		BL.retrieveFirstElement();
		answer+="After remove: " + stringList(BL) + "Size: " + BL.getSize() + "\n";
		BL.retrieveFirstElement();
		answer+="After remove: " + stringList(BL) + "Size: " + BL.getSize();
		assertTrue(answer.equals("Before remove: 1 2 10 1 Size: 4\nAfter remove: 2 10 1 Size: 3\nAfter remove: 10 1 Size: 2"));
	}
	
	@Test
	public void testBLRetrieveEnd() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		answer+="Before remove: " + stringList(BL) + "Size: " + BL.getSize() + "\n";
		BL.retrieveLastElement();
		answer+="After remove: " + stringList(BL) + "Size: " + BL.getSize() + "\n";
		BL.retrieveLastElement();
		answer+="After remove: " + stringList(BL) + "Size: " + BL.getSize();
		assertTrue(answer.equals("Before remove: 1 2 10 1 Size: 4\nAfter remove: 1 2 10 Size: 3\nAfter remove: 1 2 Size: 2"));
	}
	
	@Test
	public void testBLIterator() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		Iterator<Integer> iter = BL.iterator();
		while(iter.hasNext())
			answer+=iter.next()+" ";
		assertTrue(answer.equals("1 2 10 1 "));
	}
	
	@Test
	public void TestBLGetFirstAndLast() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		answer+=BL.getFirst() + " ";
		answer+=BL.getLast() + " ";
		BL.retrieveFirstElement();
		BL.retrieveLastElement();
		answer+=BL.getFirst() + " ";
		answer+=BL.getLast() + " ";
		assertTrue(answer.equals("1 1 2 10 "));
	}
	
	@Test
	public void TestBLGetReverseArrayList() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		ArrayList<Integer> array = BL.getReverseArrayList();
		for(int i : array)
			answer+=i+" ";
		assertTrue(answer.equals("1 10 2 1 "));
	}
	
	@Test
	public void TestBLGetReverseList() {
		String answer = "";
		BasicLinkedList<Integer> BL = new BasicLinkedList<Integer>();
		BL.addToFront(1);
		BL.addToFront(10);
		BL.addToFront(2);
		BL.addToFront(1);
		BasicLinkedList<Integer> array = BL.getReverseList();
		for(int i : array)
			answer+=i+" ";
		answer+=array.getSize();
		assertTrue(answer.equals("1 10 2 1 4"));
	}
	
	@Test
	public void TestSLAdd() {
		String answer = "";
		Comparator<Integer> integerCompare = (Integer o1, Integer o2) -> o1-o2;
		Comparator<String> stringCompare = (String o1, String o2) -> o1.compareTo(o2);
		SortedLinkedList<Integer> IntegerSL = new SortedLinkedList<Integer>(integerCompare);
		SortedLinkedList<String> StringSL = new SortedLinkedList<String>(stringCompare);
		IntegerSL.add(1);
		IntegerSL.add(2);
		IntegerSL.add(3);
		IntegerSL.add(100);
		IntegerSL.add(4);
		IntegerSL.add(9);
		IntegerSL.add(5);
		
		StringSL.add("abcde");
		StringSL.add("Abcde");
		StringSL.add("abcd");
		StringSL.add("acbde");
		StringSL.add("zab");
		
		answer+="Integer sorted list: " + stringList(IntegerSL) + IntegerSL.getSize() + "\n";
		answer+="String sorted list: " + stringList(StringSL) + StringSL.getSize();
		
		assertTrue(answer.equals(	"Integer sorted list: 1 2 3 4 5 9 100 7\n"
								+ 	"String sorted list: Abcde abcd abcde acbde zab 5"));
	}
}
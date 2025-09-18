package tests;

import java.util.*;
import org.junit.Test;

import junit.framework.TestCase;
import tree.*;

public class StudentTests extends TestCase {
	@Test
	public void testInsertAndDelete() {
		PolymorphicBST<Integer, Integer> bst = new PolymorphicBST<Integer, Integer>();
		PlaceKeysValuesInArrayLists<Integer, Integer> arr = new PlaceKeysValuesInArrayLists<Integer, Integer>();
		String ans = "";
		bst.put(10, 1);
		bst.put(1, 3);
		bst.put(5, 10);
		bst.put(-1, 19);
		bst.put(6, 3);
		bst.put(1, 4);
		bst.inorderTraversal(arr);
		ArrayList<Integer> k = arr.getKeys();
		for(int i = 0 ; i < k.size() ; i++)
			ans+=k.get(i) + " ";
		ans+="\nMax: " + bst.getMax()+" Min: "+bst.getMin()+"\n";
		ans+="Size: "+bst.size()+"\n";
		arr = new PlaceKeysValuesInArrayLists<Integer, Integer>();
		bst.remove(6);
		bst.inorderTraversal(arr);
		k = arr.getKeys();
		for(int i = 0 ; i < k.size() ; i++)
			ans+=k.get(i) + " ";
		ans+="\nSize: "+bst.size();
		assertTrue(ans.equals("-1 1 5 6 10 \n"
							+ "Max: 10 Min: -1\n"
							+ "Size: 5\n"
							+ "-1 1 5 10 \n"
							+ "Size: 4"));
	}
	
	@Test
	public void testTraversal() {
		PolymorphicBST<Integer, Integer> bst = new PolymorphicBST<Integer, Integer>();
		PlaceKeysValuesInArrayLists<Integer, Integer> arr = new PlaceKeysValuesInArrayLists<Integer, Integer>();
		String ans = "";
		bst.put(10, 1);
		bst.put(1, 3);
		bst.put(5, 10);
		bst.put(-1, 19);
		bst.put(6, 3);
		bst.put(1, 4);
		bst.rightRootLeftTraversal(arr);;
		ArrayList<Integer> k = arr.getKeys();
		for(int i = 0 ; i < k.size() ; i++)
			ans+=k.get(i) + " ";
		assertTrue(ans.equals("10 6 5 1 -1 "));
	}
	
	@Test
	public void testSearch() {
		PolymorphicBST<Integer, Integer> bst = new PolymorphicBST<Integer, Integer>();
		String ans = "";
		bst.put(10, 1);
		bst.put(1, 3);
		bst.put(5, 10);
		bst.put(-1, 19);
		bst.put(6, 3);
		bst.put(1, 4);
		ans+=bst.get(10)+" ";
		ans+=bst.get(1);
		assertTrue(ans.equals("1 4"));
	}
	
	@Test
	public void testHeight() {
		PolymorphicBST<Integer, Integer> bst = new PolymorphicBST<Integer, Integer>();
		String ans = "";
		bst.put(10, 1);
		bst.put(1, 3);
		bst.put(5, 10);
		bst.put(-1, 19);
		bst.put(6, 3);
		bst.put(1, 4);
		ans+=bst.height();
		bst.remove(6);
		ans+=" "+bst.height();
		assertTrue(ans.equals("4 3"));
	}
	
	
}
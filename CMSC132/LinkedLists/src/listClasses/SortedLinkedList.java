package listClasses;

import java.util.*;

public class SortedLinkedList<T> extends BasicLinkedList<T>{
	Comparator<T> comparator;
	public SortedLinkedList(Comparator<T> comparator) {
		super();
		this.comparator = comparator;
	}
	
	public SortedLinkedList<T> add(T element){
		size++;
		if(head == null)
		{
			head = new Node(element);
			return this;
		}
		Node curr = head;
		Node prev = head;
		while(curr != null)
		{
			if(comparator.compare(element, curr.data)<=0)
			{
				Node newNode = new Node(element);
				if (curr == head) 
				{
					newNode.next = head;
					head = newNode;
				} 
				else
				{
					prev.next = newNode;
					newNode.next = curr;
				}
				return this;
			}
			
			prev = curr;
			curr = curr.next;
		}
		
		Node newNode = new Node(element);
		prev.next = newNode;
		return this;
	}
	
	public SortedLinkedList<T> remove(T targetData){
		return (SortedLinkedList<T>) super.remove(targetData, comparator);
	}
	
	public BasicLinkedList<T> addToFront(T data){
		throw new UnsupportedOperationException("This operation is invalid for a sorted list.");
	}
	
	public BasicLinkedList<T> addToEnd(T data){
		 throw new UnsupportedOperationException("This operation is invalid for a sorted list.");
	}
}

package listClasses;

import java.util.*;

import listClasses.BasicLinkedList.Node;

public class BasicLinkedList<T> implements Iterable<T>{
	class Node{
		protected T data;
		protected Node next;
		
		Node(T data) {
			this.data = data;
			next = null;
		}
	}
	
	protected Node head;
	protected int size;
	
	public BasicLinkedList() {
		head = null;
		size = 0;
	}
	
	public BasicLinkedList(BasicLinkedList<T> b) {
		this.head = b.head;
		this.size = b.size;
	}
	
	public BasicLinkedList<T> addToFront(T data) {
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
		size++;
		return this;
	}
	
	public BasicLinkedList<T> addToEnd(T data) {
		if(head == null)
		{
			head = new Node(data);
			size++;
			return this;
		}
		Node end = head;
		while(end.next != null) 
			end = end.next;
		Node newNode = new Node(data);
		end.next = newNode;
		size++;
		return this;
	}
	
	public BasicLinkedList<T> remove(T targetData, Comparator<T> comparator){
		Node curr = head;
		Node prev = curr;
		while(curr != null) 
		{
			if(comparator.compare(targetData, curr.data) == 0)
			{
				if(curr == head)
					head = head.next;
				else
				{
					prev.next = curr.next;
					curr = prev;
				}
				size--;
			}
			prev = curr;
			curr = curr.next;
		}
		return this;
	}
	
	public BasicLinkedList<T> recursiveRemove(T targetData, Comparator<T> comparator, Node curr){
		Node prev = curr;
		if(curr == null)
			return this;
		if(comparator.compare(targetData, curr.data) == 0)
		{
			if(curr == head)
				head = head.next;
			else
			{
				prev.next = curr.next;
				curr = prev;
			}
			size--;
		}
		return recursiveRemove(targetData, comparator, curr.next);
	}
	
	public T getFirst() {
		return head.data;
	}
	
	public T getLast() {
		if(head == null)
			return null;
		Node end = head;
		while(end.next != null) 
			end = end.next;
		return end.data;
	}
	
	public int getSize() {
		return size;
	}
	

	@Override
	public Iterator<T> iterator() {
		Iterator<T> iter = new Iterator<T>() {
			Node Head = head;
			@Override
			public boolean hasNext() {
				return Head != null;
			}

			@Override
			public T next() {
				Node newNode = Head;
				Head = Head.next;
				return newNode.data;
			}
			
		};
		return iter;
	}
	
	public T retrieveFirstElement() {
		if(head == null)
			return null;
		T Data = head.data;
		head = head.next;
		size--;
		return Data;
	}
	
	public T retrieveLastElement() {
		if(head == null)
			return null;
		Node temp = null;
		Node last = head;
		while(last.next != null) 
		{
			temp = last;
			last = last.next;
		}
		T Data = last.data;
		temp.next = last.next;
		size--;
		return Data;
	}
	
	public ArrayList<T> getReverseArrayList(){
		Node newNode = head;
		ArrayList<T> array = new ArrayList<T>();
		if(head == null)
		{
			ArrayList<T> arr = new ArrayList<T>();
			return arr;
		}
		
		if(head.next == null)
		{
			ArrayList<T> arr = new ArrayList<T>();
			arr.add(head.data);
			return arr;
		}
		head = head.next;
		array.addAll(getReverseArrayList());
		array.add(newNode.data);
		head = newNode;
		return array;
	}
	
	public BasicLinkedList<T> getReverseList(){
		Node newNode = head;
		BasicLinkedList<T> array = new BasicLinkedList<T>();
		if(head == null)
		{
			BasicLinkedList<T> arr = new BasicLinkedList<T>();
			return arr;
		}
		
		if(head.next == null)
		{
			BasicLinkedList<T> arr = new BasicLinkedList<T>();
			arr.addToEnd(head.data);
			return arr;
		}
		head = head.next;
		array.addAll(getReverseList());
		array.addToEnd(newNode.data);
		head = newNode;
		return array;
	}
	
	//helper method
	public void addAll(BasicLinkedList<T> BL) {
		this.size+=BL.size;
		Node newNode = BL.head;
		Node end = newNode;
		while(end.next!=null)
			end = end.next;
		end.next = head;
		head = newNode;
	}
}
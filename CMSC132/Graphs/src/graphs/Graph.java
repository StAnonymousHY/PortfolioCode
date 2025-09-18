package graphs;

import java.util.*;

/**
 * Implements a graph. We use two maps: one map for adjacency properties 
 * (adjancencyMap) and one map (dataMap) to keep track of the data associated 
 * with a vertex. 
 * 
 * @author cmsc132
 * 
 * @param <E>
 */
public class Graph<E> {
	/* You must use the following maps in your implementation */
	private HashMap<String, HashMap<String, Integer>> adjacencyMap;
	private HashMap<String, E> dataMap;

	public Graph() 
	{
		adjacencyMap = new HashMap<>();
		dataMap = new HashMap<>();
	}
	
	public void addDirectedEdge(String startVertexName, String endVertexName, int cost)
	{
		if(dataMap.containsKey(startVertexName) && dataMap.containsKey(endVertexName))
			adjacencyMap.get(startVertexName).put(endVertexName, cost);
		else
			throw new IllegalArgumentException();
	}
	
	public void addVertex(String vertexName, E data)
	{
		if(dataMap.containsKey(vertexName))
			throw new IllegalArgumentException();
		dataMap.put(vertexName, data);
		adjacencyMap.put(vertexName, new HashMap<String, Integer>());
	}
	
	public Map<String,Integer> getAdjacentVertices(String vertexName)
	{
		return adjacencyMap.get(vertexName);
	}
	
	public int getCost(String startVertexName, String endVertexName)
	{
		if(!dataMap.containsKey(startVertexName) || !dataMap.containsKey(endVertexName))
			throw new IllegalArgumentException();
		return adjacencyMap.get(startVertexName).get(endVertexName);
	}
	
	public Set<String> getVertices()
	{
		return dataMap.keySet();
	}
	
	public E getData(String vertex)
	{
		if(!dataMap.containsKey(vertex))
			throw new IllegalArgumentException();
		return dataMap.get(vertex);
	}
	
	public String toString()
	{
		String result = "";
		Set<String> set = dataMap.keySet();
		if(!set.isEmpty())
		{
			String[] arr = getArray(set);
			sort(arr);
			result+="Vertices: [";
			for(int i = 0 ; i < arr.length ; i++)
				if(i<arr.length-1)
					result+=arr[i]+", ";
				else
					result+=arr[i];
			result+="]\nEdges:";
			for(String s : arr)
			{
				result+="\nVertex(" + s + ")--->{";
				if(!adjacencyMap.get(s).keySet().isEmpty())
				{
					String[] subarr = getArray(adjacencyMap.get(s).keySet());
					sort(subarr);
					for(int i = 0 ; i < subarr.length ; i++)
						if(i<subarr.length-1)
							result+=subarr[i]+"="+getCost(s,subarr[i])+", ";
						else
							result+=subarr[i]+"="+getCost(s,subarr[i]);
				}
				result+="}";
			}
		}
		return result;
	}
	
	public void doDepthFirstSearch(String startVertexName, CallBack<E> callback)
	{
		if(!dataMap.containsKey(startVertexName))
			throw new IllegalArgumentException();
		Set<String> visited = new LinkedHashSet<String>();
		Stack<String> discovered = new Stack<String>();
		discovered.push(startVertexName);
		while(!discovered.isEmpty())
		{
			String operating = discovered.pop();
			
			if(visited.add(operating))
			{
				callback.processVertex(operating, dataMap.get(operating));
				String[] arr = getArray(adjacencyMap.get(operating).keySet());
				sort(arr);
				for(String s : arr)
					discovered.push(s);
			}
		}
	}
	
	public void doBreadthFirstSearch(String startVertexName, CallBack<E> callback)
	{
		if(!dataMap.containsKey(startVertexName))
			throw new IllegalArgumentException();
		Set<String> visited = new LinkedHashSet<String>();
		Queue<String> discovered = new LinkedList<String>();
		discovered.offer(startVertexName);
		while(!discovered.isEmpty())
		{
			String operating = discovered.poll();
			
			if(visited.add(operating))
			{
				callback.processVertex(operating, dataMap.get(operating));
				String[] arr = getArray(adjacencyMap.get(operating).keySet());
				sort(arr);
				for(String s : arr)
					discovered.offer(s);
			}
		}
	}
	
	public int doDijkstras(String startVertexName, String endVertexName, ArrayList<String> shortestPath)
	{
		if(!dataMap.containsKey(startVertexName) || !dataMap.containsKey(endVertexName))
			throw new IllegalArgumentException();
		if(startVertexName.equals(endVertexName))
		{
			shortestPath.add(startVertexName);
			return 0;
		}
		
		HashMap<String, Pair> path = new HashMap<>();
		Set<String> visited = new HashSet<>();
		Queue<String> discovered = new LinkedList<String>();
		for(String s : dataMap.keySet())
		{
			Pair initial = new Pair(Integer.MAX_VALUE, null);
			path.put(s, initial);
		}
		path.put(startVertexName, new Pair(0, null));
		String operate = startVertexName;
		discovered.offer(operate);
		
		
		while(!discovered.isEmpty())
		{
			operate = discovered.poll();
			if(visited.add(operate))
			{
				String[] adj = getArray(getAdjacentVertices(operate).keySet());
				for(String s : adj)
				{
					discovered.offer(s);
					int original = path.get(s).dis;
					int newMin = getCost(operate,s)+path.get(operate).dis;
					if(original>newMin)
					{
						Pair newPair = new Pair(newMin, operate);
						path.put(s, newPair);
					}
				}
				discovered = sort(discovered,path);
			}
		}
		
		int result = path.get(endVertexName).dis;
		ArrayList<String> reverse = new ArrayList<String>();
		String parentV = path.get(endVertexName).parent;
		if(parentV != null)
		{
			reverse.add(endVertexName);
			while(!parentV.equals(startVertexName))
			{
				reverse.add(parentV);
				parentV = path.get(parentV).parent;
			}
			reverse.add(startVertexName);
			for(int i = reverse.size()-1 ; i >= 0 ; i--)
				shortestPath.add(reverse.get(i));
			return result;
		}
		else
		{
			shortestPath.add("None");
			return -1;
		}
	}
	
	private Queue<String> sort(Queue<String> queue, Map<String, Pair> chart) 
	{
		String[] arr = new String[queue.size()];
		for(int i = 0 ; i < arr.length ; i++)
			arr[i] = queue.poll();
		for(int i = 0 ; i < arr.length ; i++)
		{
			for(int j = i+1 ; j < arr.length ; j++)
			{
				if(chart.get(arr[i]).dis>chart.get(arr[j]).dis)
					swap(arr,i,j);
			}
		}
		
		for(int i = 0 ; i < arr.length ; i++)
			queue.offer(arr[i]);
		return queue;
	}
	
	private String[] getArray(Set<String> set)
	{
		String[] arr = new String[set.size()];
		if(set.isEmpty())
			return arr;
		int i = 0;
		for(String s : set)
			arr[i++] = s;
		return arr;
	}
	
	private void sort(String[] arr)
	{
		for(int i = 0 ; i < arr.length ; i++)
		{
			int index = i;
			for(int j = i+1 ; j < arr.length ; j++)
				if(arr[index].compareTo(arr[j])>0)
					index = j;
			swap(arr,index,i);
		}
	}
	
	private void swap(String[] arr, int index1, int index2)
	{
		String temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;
	}
	
	class Pair{
		int dis;
		String parent;
		
		public Pair(int dis, String parent)
		{
			this.dis = dis;
			this.parent = parent;
		}
	}
}
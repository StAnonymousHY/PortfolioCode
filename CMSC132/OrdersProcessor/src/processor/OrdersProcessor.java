package processor;
import java.io.*;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
public class OrdersProcessor extends Thread{
	
	private int orderNumber;
	private String baseFileName;
	private Object lock;
	private TreeMap<Integer, TreeMap<String, Integer>> chart = new TreeMap<Integer, TreeMap<String, Integer>>();

	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter item's data file name: ");
		String itemsDataName = br.readLine();
		System.out.print("Enter 'y' for multiple threads, any other character otherwise: ");
		String multi = br.readLine();
		System.out.print("Enter number of orders to process: ");
		int numberOfOrder = Integer.parseInt(br.readLine());
		System.out.print("Enter order's base filename: ");
		String baseFileName = br.readLine();
		System.out.print("Enter result's filename: ");
		String resultFileName = br.readLine();
		long startTime = System.currentTimeMillis();
		
		Map<String, Double> itemsData = new LinkedHashMap<String, Double>();
		BufferedReader BR = new BufferedReader(new FileReader(itemsDataName));
		while(BR.ready())
		{
			String line = BR.readLine();
			int cnt = 1;
			while(!line.substring(cnt-1, cnt).equals(" "))
				cnt++;
			itemsData.put(line.substring(0,cnt-1), Double.parseDouble(line.substring(cnt)));
		}
		BR.close();
		
		
		TreeMap<Integer, TreeMap<String, Integer>> Chart = new TreeMap<Integer, TreeMap<String, Integer>>();
		
		if(multi.equals("y"))	//part that runs multiple threads
		{
			Thread[] arr = new Thread[numberOfOrder];
			Object lock = new Object();
			for(int i = 1 ; i <= numberOfOrder ; i++)
			{
				OrdersProcessor OP = new OrdersProcessor(i, baseFileName, lock, Chart);
				arr[i-1] = OP;
				arr[i-1].start();
			}
			
			for(int i = 0 ; i < arr.length ; i++)
				try {
					arr[i].join();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
		}
		else					//part that do single thread
		{
			Object lock = new Object();
			for(int i = 1 ; i <= numberOfOrder ; i++)
			{
				OrdersProcessor OP = new OrdersProcessor(i, baseFileName, lock, Chart);
				OP.run();
			}
		}
		
		BufferedWriter bw = new BufferedWriter(new FileWriter(resultFileName));
		for(int i : Chart.keySet())
		{
			System.out.println("Reading order for client with id: " + i);
			bw.write("----- Order details for client with Id: "+i+" -----");
			bw.write("\n");
			double total = 0;
			for(String item : Chart.get(i).keySet())
			{
				bw.write(	"Item's name: " + item + 
							", Cost per item: $" + formatDouble(itemsData.get(item)) + 
							", Quantity: " + Chart.get(i).get(item) + 
							", Cost: $" + formatDouble(itemsData.get(item)*Chart.get(i).get(item)));
				total+=itemsData.get(item)*Chart.get(i).get(item);
				bw.write("\n");
			}
			bw.write("Order Total: $"+formatDouble(total));
			bw.write("\n");
		}
		TreeMap<String, Integer> total = new TreeMap<>();
		for(int i : Chart.keySet())
			for(String s : Chart.get(i).keySet())
				if(total.get(s) == null)
					total.put(s, Chart.get(i).get(s));
				else
					total.put(s, total.get(s)+Chart.get(i).get(s));
		
		bw.write("***** Summary of all orders *****\n");
		double finalAmt = 0;
		for(String s : total.keySet())
		{
			bw.write(	"Summary - Item's name: " + s + 
						", Cost per item: $" + formatDouble(itemsData.get(s)) + 
						", Number sold: " + total.get(s) + 
						", Item's Total: $" + formatDouble(total.get(s)*itemsData.get(s)));
			bw.write("\n");
			finalAmt += total.get(s)*itemsData.get(s);
		}
		bw.write("Summary Grand Total: $" + formatDouble(finalAmt));
		bw.write("\n");
		bw.close();
		
		long endTime = System.currentTimeMillis();
		System.out.println("Processing time (msec): " + (endTime - startTime));
		System.out.print("Results can be found in the file: "+resultFileName);
	}
	
	public OrdersProcessor(int ON, String BFN, Object lock, TreeMap<Integer, TreeMap<String, Integer>> chart)
	{
		orderNumber = ON;
		baseFileName = BFN;
		this.lock = lock;
		this.chart = chart;
	}
	
	public void run() 
	{
		String fileName = baseFileName+orderNumber+".txt";
		try {
			BufferedReader BR = new BufferedReader(new FileReader(fileName));
			String user = BR.readLine();
			int userCnt = 1;
			while(!user.substring(userCnt-1, userCnt).equals(" "))
				userCnt++;
			int userId = Integer.parseInt(user.substring(userCnt));
			while(BR.ready())
			{
				String items = BR.readLine();
				int cnt = 1;
				while (!items.substring(cnt - 1, cnt).equals(" "))
					cnt++;
				synchronized(lock)
				{
					if (chart.get(userId) != null) 
					{
						if(chart.get(userId).get(items.substring(0, cnt - 1)) != null)
						{
							int amt = chart.get(userId).get(items.substring(0, cnt - 1)) + 1;
							chart.get(userId).put(items.substring(0, cnt - 1), amt);
						}
						else
						{
							TreeMap<String, Integer> newMap = chart.get(userId);
							newMap.put(items.substring(0, cnt - 1), 1);
							chart.put(userId, newMap);
						}
					}
					else
					{
						TreeMap<String, Integer> newMap = new TreeMap<String, Integer>();
						newMap.put(items.substring(0, cnt - 1), 1);
						chart.put(userId, newMap);
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public TreeMap<Integer, TreeMap<String, Integer>> getChart(){
		return chart;
	}
	
	public static String formatDouble(double number) {
		String result = Double.toString(number);
		int cnt = 0;
		while (!result.substring(cnt, cnt + 1).equals("."))
			cnt++;
		String BD = result.substring(0, cnt);
		String AD = result.substring(cnt + 1);
		System.out.println(BD + " " + AD);
		if (AD.length() < 2)
			AD += "0";
		char[] array = BD.toCharArray();
		StringBuilder SB = new StringBuilder("");
		cnt = 0;
		for (int i = array.length - 1; i >= 0; i--) 
		{
			SB.insert(0, array[i]);
			cnt++;
			if (cnt % 3 == 0 && i != 0)
				SB.insert(0, ",");

		}
		BD = SB.toString();
		result = BD + "." + AD;
		return result;
	}
}

package model;

import java.util.*;

public class WebPage implements Comparable<WebPage>{
	
	private String title;
	private ArrayList<Element> list = new ArrayList<Element>();
	private int listCnt;
	private int paraCnt;
	private int tableCnt;
	private double tableUtil;

	public WebPage(String title) {
		this.title = new String(title);
		listCnt = 0;
		paraCnt = 0;
		tableCnt = 0;
		tableUtil = 0;
	}
	
	public int addElement(Element item) {
		list.add(item);
		if(!(item instanceof TagElement))
			return -1;
		if(item instanceof ListElement)
			listCnt++;
		if(item instanceof ParagraphElement)
			paraCnt++;
		if(item instanceof TableElement)
		{
			tableCnt++;
			tableUtil+=((TableElement)item).getTableUtilization();
		}
		return ((TagElement)item).getId();
	}
	
	public String stats() {
		String stat = "";
		stat+="List Count: " + listCnt;
		stat+="Paragraph Count: " + paraCnt;
		stat+="Table Count: " + tableCnt;
		stat+="TableElement Utilization: " + (tableUtil/tableCnt)*100;
		return stat;
	}
	
	@Override
	public int compareTo(WebPage WB) {
		return this.title.compareTo(WB.title);
	}
	
	public static void enableId(boolean choice) {
		TagElement.enableId(choice);
	}
	
	public Element findElement(int id) {
		for(Element e : list)
			if(e instanceof TagElement)
				if(((TagElement)e).getId() == id)
					return e;
		return null;
	}

	public String getWebPageHTML(int indentation) {
		String HTML = "<!doctype html>\n"
				+ "<html>\n"
				+ Utilities.spaces(indentation) + "<head>\n"
						+ Utilities.spaces(indentation+3) + "<meta charset=\"utf-8\"/>\n"
								+ Utilities.spaces(indentation+3) + "<title>" + title + "</title>\n"
										+ Utilities.spaces(indentation) + "</head>\n"
												+ Utilities.spaces(indentation) + "<body>\n";
		for(Element e : list)
			HTML+=e.genHTML(indentation+6);
		HTML+=Utilities.spaces(indentation) + "</body>\n"+ "</html>"; 
		return HTML;
	}
}

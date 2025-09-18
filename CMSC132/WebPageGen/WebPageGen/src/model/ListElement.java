package model;

import java.util.*;

public class ListElement extends TagElement{
	
	private ArrayList<Element> list = new ArrayList<Element>();
	public ListElement(boolean ordered, String attributes) {
		super("ol",true,new TextElement(""),attributes);
		if(!ordered)
			setTagName("ul");
	}

	public void addItem(Element item) {
		list.add(item);
	}
	
	public String genHTML(int indentation) {
		String HTML = Utilities.spaces(indentation)+getStartTag()+"\n";
		for(Element item : list)
		{
			HTML+=Utilities.spaces(indentation+3)+"<li>\n";
			HTML+=Utilities.spaces(indentation+6)+item.genHTML(0);
			HTML+=Utilities.spaces(indentation+3)+"</li>\n";
		}
		HTML+=getEndTag();
		return HTML;
	}
}

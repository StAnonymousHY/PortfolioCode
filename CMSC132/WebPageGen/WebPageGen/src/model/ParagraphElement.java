package model;

import java.util.*;

public class ParagraphElement extends TagElement{
	
	private ArrayList<Element> paragraph = new ArrayList<Element>();
	
	public ParagraphElement(String attributes) {
		super("p", true, new TextElement(""),attributes);
	}
	
	public void addItem(Element item) {
		paragraph.add(item);
	}
	
	public String genHTML(int indentation) {
		String HTML = Utilities.spaces(indentation) + super.getStartTag() + "\n";
		for(Element item:paragraph) 
		{
			HTML+=item.genHTML(indentation+3)+"\n";
		}
		HTML+=Utilities.spaces(indentation) + super.getEndTag();
		return HTML;
	}
}

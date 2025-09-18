package model;

public class HeadingElement extends TagElement{
	private int level;
	public HeadingElement(Element content, int level, String attributes){
		super("h"+level, true, content, attributes);
		this.level = level;
	}
	
	public String genHTML(int indentation) {
		String HTML = "";
		HTML+=Utilities.spaces(indentation);
		HTML+=super.getStartTag();
		HTML+=super.genHTML(0);
		HTML+=super.getEndTag();
		return HTML;
	}
}

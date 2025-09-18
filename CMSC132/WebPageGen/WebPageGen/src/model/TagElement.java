package model;

public class TagElement implements Element{
	
	private String tagName;
	private boolean endTag;
	private Element content;
	private String attributes;
	private static boolean IDEnable = true;
	private int ID;
	private static int IDHis=1;
	
	public TagElement(String tagName, boolean endTag, Element content, String attributes) {
		this.tagName = tagName;
		this.endTag = endTag;
		this.content = content;
		this.attributes = attributes;
		ID = IDHis;
		IDHis++;
	}

	public int getId() {
		return ID;
	}
	
	public String getStringId() {
		return tagName+ID;
	}
	
	public String getStartTag() {
		String startTag = "<"+tagName;
		if(IDEnable)
			startTag+=" id=\""+getStringId()+"\"";
		if(attributes == null)
			startTag+=">";
		else
			startTag+=" "+attributes+">";
		return startTag;
	}
	
	public String getEndTag() {
		String endTag = "";
		if(this.endTag)
			endTag+="</"+tagName+">";
		return endTag;
	}
	
	public void setAttributes(String attributes) {
		this.attributes = attributes;
	}
	
	public static void resetIds() {
		IDHis = 1;
	}
	
	public static void enableId(boolean choice) {
		IDEnable = choice;
	}
	
	@Override
	public String genHTML(int indentation) {
		return content.genHTML(indentation);
	}
	
	public boolean getEnable() {
		return IDEnable;
	}

	public String getAttributes() {
		return attributes;
	}
	
	public void setTagName(String name) {
		tagName = name;
	}
}

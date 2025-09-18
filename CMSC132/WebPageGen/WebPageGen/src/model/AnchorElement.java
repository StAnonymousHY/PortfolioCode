package model;

public class AnchorElement extends TagElement{
	private String url;
	private String linkText;
	public AnchorElement(String url, String linkText, String attributes) {
		super("a", true, new TextElement(linkText), attributes);
		this.url = new String(url);
		this.linkText = new String(linkText);
	}
	
	public String getLinkText() {
		return linkText;
	}
	
	public String getUrlText() {
		return url;
	}
	
	public String getStartTag() {
		String start = "<a";
		if(getEnable())
			start+=" id=\""+getStringId()+"\"";
		start+=" href=\""+url+"\"";
		if(getAttributes() == null)
			start+=">";
		else
			start+=" "+getAttributes()+">";
		return start;
	}
	
	public String genHTML(int indentation) {
		String HTML = "";
		HTML+=Utilities.spaces(indentation);
		HTML+=getStartTag();
		HTML+=linkText;
		HTML+=super.getEndTag();
		return HTML;
	}
}

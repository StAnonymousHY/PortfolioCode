package model;

public class ImageElement extends TagElement{
	private String imageURL;
	private int width;
	private int height;
	private String alt;
	public ImageElement(String imageURL, int width, int height, String alt, String attributes) {
		super("img", false, new TextElement(""), attributes);
		this.imageURL = new String(imageURL);
		this.width = width;
		this.height = height;
		this.alt = new String(alt);
	}
	
	public String getImageURL() {
		return imageURL;
	}
	
	public String getStartTag() {
		String start = "<img";
		if(getEnable())
			start+=" id=\""+getStringId()+"\"";
		start+=" src=\""+imageURL+"\" width=\""+width+"\" height=\""+height+"\" alt=\""+alt+"\"";
		if(getAttributes() == null)
			start+=">";
		else
			start+=" "+getAttributes()+">";
		return start;
	}
	
	public String genHTML(int indentation) {
		return Utilities.spaces(indentation) + getStartTag();
	}
}

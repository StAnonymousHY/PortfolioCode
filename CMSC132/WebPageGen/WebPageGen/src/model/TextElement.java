package model;

public class TextElement implements Element{

	private String text;
	
	public TextElement(String text) {
		this.text = new String(text);
	}

	@Override
	public String genHTML(int indentation) {
		String HTML = "";
		HTML+=Utilities.spaces(indentation);
		HTML+=text;
		return HTML;
	}
}

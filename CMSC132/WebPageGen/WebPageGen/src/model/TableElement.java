package model;

public class TableElement extends TagElement{
	
	private Element[][] table;
	public TableElement(int rows, int cols, String attributes) {
		super("table",true,new TextElement(""),attributes);
		table = new Element[rows][cols];
		for(int i = 0 ; i < rows ; i++)
			for(int j = 0 ; j < cols ; j++)
				table[i][j] = null;
	}

	public void addItem(int rowIndex, int colIndex, Element item) {
		table[rowIndex][colIndex] = item;
	}
	
	public double getTableUtilization() {
		double cnt = 0;
		for(Element[] i : table)
			for(Element j : i)
				if(j != null)
					cnt++;
		return cnt/(table.length*table[0].length);
	}
	
	public String genHTML(int indentation) {
		String HTML = Utilities.spaces(indentation) + getStartTag() + "\n";
		for(int i = 0 ; i < table.length ; i++)
		{
			HTML+=Utilities.spaces(indentation+3)+"<tr>";
			for(int j = 0 ; j < table[0].length ; j++)
			{
				HTML+="<td>";
				if(table[i][j] != null)
					HTML+=table[i][j].genHTML(0);
				HTML+="</td>";
			}
			HTML+="</tr>";
			HTML+="\n";
		}
		HTML+=getEndTag();
		return HTML;
	}
}

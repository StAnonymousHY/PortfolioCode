package onlineTest;

public class TFQuestion extends Question{
	private boolean answer;
	public TFQuestion(String text, double point, boolean answer) {
		super(text, point);
		this.answer = answer;
	}
	
	public boolean getAnswer() {
		return answer;
	}
	
	public double getScore(boolean answer) {
		return (this.answer == answer)?super.getPoint():0;
	}
	
	public String toString() {
		String result = super.toString();
		if(answer)
			result+="Correct Answer: True\n";
		else
			result+="Correct Answer: False\n";
		return result;
	}
}

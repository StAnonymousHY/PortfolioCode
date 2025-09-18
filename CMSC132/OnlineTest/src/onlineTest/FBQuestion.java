package onlineTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class FBQuestion extends Question{
	
	private String[] answer;

	public FBQuestion(String text, double point, String[] answer) {
		super(text, point);
		this.answer = new String[answer.length];
		Arrays.sort(answer);
		for(int i = 0 ; i < answer.length ; i++)
			this.answer[i] = new String(answer[i]);
	}

	public String[] getAnswer() {
		return answer;
	}
	
	public double getScore(String[] answer) {
		double cnt = 0;
		for(int i = 0 ; i < this.answer.length ; i++)
		{
			for(int j = 0 ; j < answer.length ; j++)
				if(this.answer[i].equals(answer[j]))
				{
					cnt+=1;
					break;
				}
		}
		return super.getPoint()*(cnt/this.answer.length);
	}
	
	public String toString() {
		String result = super.toString();
		result+="Correct Answer: [";
		for(int i = 0 ; i < answer.length-1 ; i++)
			result+=answer[i] + ", ";
		result+=answer[answer.length-1]+"]\n";
		return result;
	}
}

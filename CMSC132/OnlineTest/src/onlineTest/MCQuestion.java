package onlineTest;

import java.util.Arrays;

public class MCQuestion extends Question{
	
	private String[] answer;

	public MCQuestion(String text, double point, String[] answer) {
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
		if(this.answer.length != answer.length)
			return 0;
		boolean flag = true;
		for(int i = 0 ; i < answer.length ; i++)
		{
			for(int j = 0 ; j < answer.length ; j++)
				if(this.answer[i].equals(answer[j]))
				{
					flag = false;
				}
			if(flag)
				return 0;
			flag = true;
		}
		flag = true;
		for(int i = 0 ; i < answer.length ; i++)
		{
			for(int j = 0 ; j < answer.length ; j++)
				if(answer[i].equals(this.answer[j]))
				{
					flag = false;
				}
			if(flag)
				return 0;
			flag = true;
		}
		return super.getPoint();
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

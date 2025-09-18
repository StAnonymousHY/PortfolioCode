package onlineTest;

import java.io.*;

public class Question implements Serializable{
	private String text;
	private double point;
	
	public Question(String text, double point) {
		this.text = text;
		this.point = point;
	}
	
	public double getPoint() {
		return point;
	}
	
	public String getText() {
		return text;
	}
	
	public String toString() {
		String answer = "";
		answer+="Question Text: " + text + "\n";
		answer+="Points: " + point + "\n";
		return answer;
	}
}

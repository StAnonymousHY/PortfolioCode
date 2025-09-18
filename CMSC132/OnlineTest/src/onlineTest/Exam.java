package onlineTest;

import java.util.*;
import java.io.*;

public class Exam implements Serializable{
	private String title;
	private HashMap<Integer, Question> content = new HashMap<Integer, Question>();
	
	public Exam(String title) {
		this.title = title;
	}
	
	public HashMap<Integer, Question> getContent(){
		return content;
	}
	
	public void addTFQ(int questionNumber, String text, double points, boolean answer) {
		content.put(questionNumber, new TFQuestion(text, points, answer));
	}
	
	public void addMCQ(int questionNumber, String text, double points, String[] answer) {
		content.put(questionNumber, new MCQuestion(text, points, answer));
	}
	
	public void addFBQ(int questionNumber, String text, double points, String[] answer) {
		content.put(questionNumber, new FBQuestion(text, points, answer));
	}
	
	public double getFullCredit() {
		double fullCredit = 0;
		for(Question q : content.values())
			fullCredit+=q.getPoint();
		return fullCredit;
	}
	
	public String toString() {
		return null;
	}
}
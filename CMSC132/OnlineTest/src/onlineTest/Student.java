package onlineTest;

import java.util.*;
import java.io.*;

public class Student implements Serializable{
	private String name;
	private HashMap<Integer, Double> exams = new HashMap<Integer, Double>();
	private HashMap<Integer, HashMap<Integer, Double>> answers = new HashMap<Integer, HashMap<Integer, Double>>();
	
	public Student(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	public Student(String name, HashMap<Integer, Double> exams) {
		this.name = name;
		this.exams = exams;
	}
	
	public void addExam(int examId) {
		exams.put(examId, 0.0);
	}
	
	public HashMap<Integer, Double> getDetail(int examId) {
		return answers.get(examId);
	}
	
	public void storeDetail(int examId, int questionNumber, double score) {
		if(answers == null)
		{
			HashMap<Integer, Double> HM = new HashMap<Integer, Double>();
			HM.put(questionNumber, score);
			answers.put(examId, HM);
			return;
		}
		if(answers.containsKey(examId))
		{
			answers.get(examId).put(questionNumber, score);
			return;
		}
		HashMap<Integer, Double> HM = new HashMap<Integer, Double>();
		HM.put(questionNumber, score);
		answers.put(examId, HM);
	}
	
	public void addScore(int examId, double score) {
		double newScore = exams.get(examId);
		newScore+=score;
		exams.put(examId, newScore);
	}
	
	public HashMap<Integer, Double> getExams(){
		return exams;
	}
	
	public double getGrade(int examId) {
		return exams.get(examId);
	}
}

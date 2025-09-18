package onlineTest;

import java.util.*;
import java.io.*;

public class SystemManager implements Manager,Serializable{
	
	private static final long serialVersionUID = 1L;
	private HashMap<Integer,Exam> exams = new HashMap<Integer, Exam>();
	private ArrayList<Student> studentList = new ArrayList<Student>();
	String[] letterGrades;
	double[] cutoffs;
	
	@Override
	public boolean addExam(int examId, String title) {
		if(exams == null)
		{
			exams.put(examId, new Exam(title));
			return true;
		}
		if(exams.containsKey(examId))
			return false;
		exams.put(examId, new Exam(title));
		return true;
	}

	@Override
	public void addTrueFalseQuestion(int examId, int questionNumber, String text, double points, boolean answer) {
		exams.get(examId).addTFQ(questionNumber, text, points, answer);
	}

	@Override
	public void addMultipleChoiceQuestion(int examId, int questionNumber, String text, double points, String[] answer) {
		exams.get(examId).addMCQ(questionNumber, text, points, answer);
	}

	@Override
	public void addFillInTheBlanksQuestion(int examId, int questionNumber, String text, double points,
			String[] answer) {
		exams.get(examId).addFBQ(questionNumber, text, points, answer);
	}

	@Override
	public String getKey(int examId) {
		String result = "";
		for(Question q : exams.get(examId).getContent().values())
			result+=q.toString();
		return result;
	}

	@Override
	public boolean addStudent(String name) {
		if(studentList == null)
		{
			studentList.add(new Student(name));
			return true;
		}
		for(Student s : studentList)
			if(s.getName().equals(name))
				return false;
		studentList.add(new Student(name));
		studentList.sort((Student o1, Student o2) -> o1.getName().compareTo(o2.getName()));
		return true;
	}

	@Override
	public void answerTrueFalseQuestion(String studentName, int examId, int questionNumber, boolean answer) {
		int index = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
				break;
			index++;
		}
		
		if(index == studentList.size())
			return;
		
		if(!studentList.get(index).getExams().containsKey(examId))
			studentList.get(index).addExam(examId);
		
		double score = ((TFQuestion)(exams.get(examId).getContent().get(questionNumber))).getScore(answer);
		
		studentList.get(index).storeDetail(examId, questionNumber, score);
		
		studentList.get(index).addScore(examId, score);
	}

	@Override
	public void answerMultipleChoiceQuestion(String studentName, int examId, int questionNumber, String[] answer) {
		int index = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
				break;
			index++;
		}
		
		if(index == studentList.size())
			return;
		
		if(!studentList.get(index).getExams().containsKey(examId))
			studentList.get(index).addExam(examId);
		
		double score = ((MCQuestion)(exams.get(examId).getContent().get(questionNumber))).getScore(answer);
		
		studentList.get(index).storeDetail(examId, questionNumber, score);
		
		studentList.get(index).addScore(examId, score);
	}

	@Override
	public void answerFillInTheBlanksQuestion(String studentName, int examId, int questionNumber, String[] answer) {
		int index = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
				break;
			index++;
		}
		
		if(index == studentList.size())
			return;
		
		if(!studentList.get(index).getExams().containsKey(examId))
			studentList.get(index).addExam(examId);
		
		double score = ((FBQuestion)(exams.get(examId).getContent().get(questionNumber))).getScore(answer);
		
		studentList.get(index).storeDetail(examId, questionNumber, score);
		
		studentList.get(index).addScore(examId, score);
	}

	@Override
	public double getExamScore(String studentName, int examId) {
		for(Student s : studentList)
			if(s.getName().equals(studentName))
				return s.getExams().get(examId);
		return -1;
	}

	@Override
	public String getGradingReport(String studentName, int examId) {
		String result = "";
		int index = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
				break;
			index++;
		}
		
		if(index == studentList.size())
			return null;
		
		HashMap<Integer, Double> details = studentList.get(index).getDetail(examId);
		
		double studentScore = 0;
		double fullScore = 0;
		
		for(int i : details.keySet())
		{
			result += "Question #" + i + " " + details.get(i) + " points out of " + exams.get(examId).getContent().get(i).getPoint() + "\n";
			studentScore+=details.get(i);
			fullScore+= exams.get(examId).getContent().get(i).getPoint();
		}
		result += "Final Score: " + studentScore + " out of " + fullScore;
		return result;
	}

	@Override
	public void setLetterGradesCutoffs(String[] letterGrades, double[] cutoffs) {
		this.letterGrades = letterGrades;
		this.cutoffs = cutoffs;
	}

	@Override
	public double getCourseNumericGrade(String studentName) {
		double totalScore = 0;
		double totalFullScore = 0;
		int cnt = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
			{
				for(double score : s.getExams().values())
					totalScore+=score;
				cnt = s.getExams().values().size();
				return totalScore/cnt;
			}
		}
		return -1;
	}

	@Override
	public String getCourseLetterGrade(String studentName) {
		double totalScore = 0;
		ArrayList<Double> Scores = new ArrayList<Double>();
		double totalFullScore = 0;
		int cnt = 0;
		int count = 0;
		for(Student s : studentList)
		{
			if(s.getName().equals(studentName))
			{
				for(double score : s.getExams().values())
					Scores.add(score);
				for(int Id : s.getExams().keySet())
				{
					totalFullScore=exams.get(Id).getFullCredit();
					totalScore+=(Scores.get(count)/totalFullScore)*100;
					count++;
				}
				cnt = s.getExams().values().size();
			}
		}
		double score = totalScore/cnt;
		for(int i = 0 ; i < cutoffs.length ; i++)
			if(score>=cutoffs[i])
				return letterGrades[i];
		return null;
	}

	@Override
	public String getCourseGrades() {
		String result = "";
		for(Student s : studentList)
			result+=s.getName() + " " + this.getCourseNumericGrade(s.getName()) + " " + this.getCourseLetterGrade(s.getName()) + "\n";
		return result;
	}

	@Override
	public double getMaxScore(int examId) {
		double max = 0;
		for(Student s : studentList)
			if(s.getExams().containsKey(examId))
				if(max<s.getExams().get(examId))
					max = s.getExams().get(examId);
		return max;
	}

	@Override
	public double getMinScore(int examId) {
		double min = 100;
		for(Student s : studentList)
			if(s.getExams().containsKey(examId))
				if(min>s.getExams().get(examId))
					min = s.getExams().get(examId);
		return min;
	}

	@Override
	public double getAverageScore(int examId) {
		double total = 0;
		int cnt = 0;
		for(Student s : studentList)
			if(s.getExams().containsKey(examId))
			{
					total += s.getExams().get(examId);
					cnt++;
			}
		if(cnt == 0)
			return -1;
		return total/cnt;
	}

	@Override
	public void saveManager(Manager manager, String fileName) {
		try
		{
			File f = new File(fileName);
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(f));
			oos.writeObject(manager);
			oos.close();
		}
		catch(IOException e)
		{
			System.err.println(e.getMessage());
		}
	}

	@Override
	public Manager restoreManager(String fileName) {
		File f = new File(fileName);
		if(!f.exists())
			return new SystemManager();
		SystemManager sm = new SystemManager();
		try
		{
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
			sm = (SystemManager)ois.readObject();
			ois.close();
			return sm;
		}
		catch(IOException e)
		{
			System.err.println(e.getMessage());
		}
		catch (ClassNotFoundException e) 
		{
			System.err.println(e.getMessage());
		}
		
		return sm;
	}

}

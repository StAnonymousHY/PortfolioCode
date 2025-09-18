package cmdLineInterpreter;

import onlineTest.*;
import java.io.*;
import java.util.*;

/**
 * 
 * By running the main method of this class we will be able to
 * execute commands associated with the SystemManager.  This command
 * interpreter is text based. 
 *
 */
public class Interpreter {
	
	public static void main(String[] args) throws IOException{
		SystemManager sm = new SystemManager();
		sm = (SystemManager) sm.restoreManager("SystemManager.txt");
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int choice = 0;
		while(choice != 6)
		{
			String menu = "Enter 1 to add a student\n";
			menu+="Enter 2 to add an exam\n";
			menu+="Enter 3 to add a true/false question\n";
			menu+="Enter 4 to answer a true/false question\n";
			menu+="Enter 5 to get the exam score for a student\n";
			menu+="Enter 6 to quit";
			
			System.out.println(menu);
			
			choice = Integer.parseInt(br.readLine());
			
			
			if(choice == 1)
			{
				System.out.println("Please enter the name of the student");
				String name = br.readLine();
				if(!sm.addStudent(name))
				{
					System.out.println("Student already exist");
					continue;
				}
				System.out.println("Student add successfully");
			}
			else if(choice == 2)
			{
				System.out.println("Please enter the exam ID");
				int examId = Integer.parseInt(br.readLine());
				System.out.println("Please enter the title of the exam");
				String title = br.readLine();
				if(!sm.addExam(examId, title))
				{
					System.out.println("Exam already exist");
				}
				System.out.println("Exam add successfully");
			}
			else if(choice == 3)
			{
				System.out.println("Please enter the exam ID");
				int examId = Integer.parseInt(br.readLine());
				System.out.println("Please enter the quetion number");
				int QuestionNumber = Integer.parseInt(br.readLine());
				System.out.println("Please enter the text of the question");
				String text = br.readLine();
				System.out.println("Please enter the point of this question");
				double point = Double.parseDouble(br.readLine());
				System.out.println("Please enter the answer for this question");
				boolean answer = Boolean.parseBoolean(br.readLine());
				sm.addTrueFalseQuestion(examId, QuestionNumber, text, point, answer);
			}
			else if(choice == 4)
			{
				System.out.println("Please enter the name of the student");
				String name = br.readLine();
				System.out.println("Please enter the exam ID");
				int examId = Integer.parseInt(br.readLine());
				System.out.println("Please enter the quetion number");
				int QuestionNumber = Integer.parseInt(br.readLine());
				System.out.println("Please enter the answer for this question");
				boolean answer = Boolean.parseBoolean(br.readLine());
				sm.answerTrueFalseQuestion(name, examId, QuestionNumber, answer);
			}
			else if(choice == 5)
			{
				System.out.println("Please enter the name of the student");
				String name = br.readLine();
				System.out.println("Please enter the exam ID");
				int examId = Integer.parseInt(br.readLine());
				double score = sm.getExamScore(name, examId);
				System.out.println("The score of " + name + " for exam #" + examId + " is " + score);
			}
		}
		
		sm.saveManager(sm, "SystemManager.txt");
	}
}

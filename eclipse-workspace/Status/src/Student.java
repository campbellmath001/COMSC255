import java.util.Arrays;
import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Student implements Status {
	//instance variables
	private int id;
	private String name;
	private double[] examScores;
	
	//constructor
	public Student() {
		super();
	}
	
	public Student(int id, String name, double[] examScores) {
		super();
		this.id = id;
		this.name = name;
		this.examScores = examScores.clone();
	}
	
	public String findGrade() {
		String grade ="";
		double avg = getExamAvg();
		
		if (avg >= 90) {
			grade = "A";
		}
		else if (avg >=80) {
			grade = "B";
		}
		else if (avg >= 70) {
			grade = "C";
		}
		else if (avg >= 60) {
			grade = "D";
		}
		else {
			grade = "F";
		}
		
		return grade;
	}
	
	//getters
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public double getExamAvg() {
		double sum = 0;
		int n = examScores.length;
		
		for(int i = 0; i < n; i++) {
			sum = sum + examScores[i];
		}
		
		return sum/n;
	}
	
	//print method
	public String printGrade() {
		return id + " " + name + " (" + findGrade() +")";
	}
	
	public static Student queryUser() {
		
		String in = JOptionPane.showInputDialog("Enter id, name, number of exams, [exam scores] seperated by commas: \n");
		int nExams = 0;
		
		StringTokenizer stk = new StringTokenizer(in, ",");
		
		int id = Integer.parseInt(stk.nextToken().trim());
		
		String name = stk.nextToken().trim();
		
		nExams = Integer.parseInt(stk.nextToken().trim());
		
		//create and populate array to store exams
		double[] examScores = new double[nExams];
		
		for(int j = 0; j < nExams; j++) {
			examScores[j] = Double.parseDouble(stk.nextToken().trim());
		}
		
		return new Student(id, name, examScores);
	}
	
	@Override
	public String getStatus() {	
		String out = this.getClass().getName() + "\n";
		out = out + "id = " + this.getId() + ", ";
		out= out + "name = " + this.getName() + ", ";
		out = out + "scores = " + Arrays.toString(this.examScores);
		return (out + "\n");
	}
}

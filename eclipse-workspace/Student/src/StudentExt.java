import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class StudentExt extends Student {
	//instance fields
	String gradeType;
	
	public StudentExt() {
		super();
	}

	public StudentExt(int id, String name, double[] examScores, String gradeType) {
		super(id, name, examScores);
		this.gradeType = gradeType;
	}
	
	@Override
	public String findGrade() {
		String grade ="";
		grade = super.findGrade();
		if (gradeType.equalsIgnoreCase("credit")) {
			if (grade.equalsIgnoreCase("D") || grade.equalsIgnoreCase("F")) {
				grade = "NCR";
			}
			else { //pass
				grade ="CR";
			}
		}
		return grade;
	}
	
	public static StudentExt[] queryUser() {
		//construct an object array by querying user
		//query user
		
		StudentExt[] sArray;
		
		sArray = new StudentExt[Integer.parseInt(JOptionPane.showInputDialog("How many students?: "))];
		
		for(int i = 0; i < sArray.length; i++) {
			String in = JOptionPane.showInputDialog("Enter id, name, number of exams, [exam scores], grade Type seperated by commas: \n");

			StringTokenizer stk = new StringTokenizer(in, ",");
			
			int id = Integer.parseInt(stk.nextToken().trim());
			
			String name = stk.nextToken().trim();
			
			int nExams = Integer.parseInt(stk.nextToken().trim());
			
			//create and populate array to store exams
			double[] examScores = new double[nExams];
			
			for(int j = 0; j < nExams; j++) {
				examScores[j] = Double.parseDouble(stk.nextToken().trim());
			}
			
			String gradeType = stk.nextToken();
			
			sArray[i] = new StudentExt(id, name, examScores, gradeType);
		}
		
		return sArray;
	}
	
	public static StudentExt[] fromCSV(String in) {
		//doesn't work with Joptionpane...
		StringTokenizer stkList = new StringTokenizer(in, "\n");
		
		StudentExt[] sArray;
		
		sArray = new StudentExt[stkList.countTokens()];
		
		for(int i = 0; i < sArray.length; i++) {
			StringTokenizer stkStudent = new StringTokenizer(stkList.nextToken(), ",");
			
			int id = Integer.parseInt(stkStudent.nextToken());
			String name = stkStudent.nextToken();
			int nExams = Integer.parseInt(stkStudent.nextToken());
			
			double[] examScores = new double[nExams];
			
			for(int j = 0; j < examScores.length; j++) {
				examScores[j] = Double.parseDouble(stkStudent.nextToken());  
			}
			
			String gradeType = stkStudent.nextToken();
			
			sArray[i] = new StudentExt(id, name, examScores, gradeType);
			
		}
		
		return sArray;
	}
	
	public static StudentExt fromLine(String in) {
		StudentExt student;
		
		StringTokenizer stkStudent = new StringTokenizer(in, ",");
		
		int id = Integer.parseInt(stkStudent.nextToken().trim());
		String name = stkStudent.nextToken().trim();
		int nExams = Integer.parseInt(stkStudent.nextToken().trim());
		
		double[] examScores = new double[nExams];
		
		for(int j = 0; j < examScores.length; j++) {
			examScores[j] = Double.parseDouble(stkStudent.nextToken().trim());  
		}
		
		String gradeType = stkStudent.nextToken().trim();
		
		student = new StudentExt(id, name, examScores, gradeType);
		return student;
	}
	
	public static StudentExt[] fromFile(String inFile) throws Exception {
		StudentExt[] students;
		int nLines = 0;
		//create buffer object
	    BufferedReader in = new BufferedReader(new FileReader(inFile));

		//scan file to determine number of lines
		do {
			if(in.ready()) { //ensure it is nonempty
				nLines++;
				in.readLine();
			}
			
		} while(in.ready());
		//close in
		in.close();
		//initialize array
		students = new StudentExt[nLines];
		//recreate buffer
		BufferedReader in2 = new BufferedReader(new FileReader(inFile));
		//populate array
		for(int i = 0; i < nLines; i++) {
			//use static fromLine to populate
			students[i] = StudentExt.fromLine(in2.readLine());
		}
		in2.close();
		
		return students;
	}
	public static void gradesToFile(StudentExt[] students) throws Exception {
		//create print writer object
		PrintWriter pw = new PrintWriter(new FileWriter("out.txt"));
		pw.print(printGrades(students));
		pw.flush();
		
		pw.close();
	}
	public static String printGrades(StudentExt[] students) {
		String[] gradeBins = new String[7];
		
		//initialize strings to an empty string
		for(int i = 0; i < gradeBins.length; i++) {
			gradeBins[i] = "";
		}
		
		for(int i = 0; i < students.length; i++ ) {
			String grade = students[i].findGrade();
			
			if (grade.equalsIgnoreCase("A")) {
				gradeBins[0] = gradeBins[0] + students[i].printGrade() + "\n";
			}
			else if (grade.equalsIgnoreCase("B")) {
				gradeBins[1] = gradeBins[1] + students[i].printGrade() + "\n";
			}
			else if (grade.equalsIgnoreCase("C")) {
				gradeBins[2] = gradeBins[2] + students[i].printGrade() + "\n";
			}
			else if (grade.equalsIgnoreCase("D")) {
				gradeBins[3] = gradeBins[3] + students[i].printGrade() + "\n";
			}
			else if (grade.equalsIgnoreCase("F")) { 
				gradeBins[4] = gradeBins[4] + students[i].printGrade() + "\n";
			}
			else if (grade.equalsIgnoreCase("CR")){
				gradeBins[5] = gradeBins[5] + students[i].printGrade() + "\n";
			}
			else { //ncr
				gradeBins[6] = gradeBins[6] + students[i].printGrade() + "\n";
			}
		}
		
		//construct Output string
		String out = "";
		
		for (int i = 0; i < gradeBins.length; i++) {
			out = out + gradeBins[i];
		}
		
		return out;
	}

}

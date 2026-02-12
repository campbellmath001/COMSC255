import javax.swing.JOptionPane;

public class TestStudentExtFileIO {

	public static void main(String[] args) throws Exception {
		StudentExt[] students = StudentExt.fromFile("/home/michael/eclipse-workspace/Student/src/in.txt");
		
		JOptionPane.showMessageDialog(null, StudentExt.printGrades(students) + "\n\n Press OK to save to out.txt");
		
		//write to file
		StudentExt.gradesToFile(students);

		
	}

}

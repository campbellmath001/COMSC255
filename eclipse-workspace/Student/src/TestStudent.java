import javax.swing.JOptionPane;

public class TestStudent {

	public static void main(String[] args) {
		int nStudents;
		Student[] students;
		
		nStudents=Integer.parseInt(JOptionPane.showInputDialog("Enter number of students:"));
		
		//initialize array
		students = new Student[nStudents];
		
		for(int i = 0; i < students.length; i++ ) {
			students[i] = new Student();
		}
		
		//construct the output
		
		//bins to sort students into by grade
		String[] gradeBins = new String[5];
		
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
			else { //F grade
				gradeBins[4] = gradeBins[4] + students[i].printGrade() + "\n";
			}
		}
		
		//construct Output string
		String out = "";
		
		for (int i = 0; i < gradeBins.length; i++) {
			out = out + gradeBins[i];
		}
		
		JOptionPane.showMessageDialog(null, out);
		
	}

}

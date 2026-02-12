
public class TestStudentExt {

	public static void main(String[] args) {
		
		StudentExt[] students = StudentExt.queryUser();
		
		StudentExt.printGrades(students);
				
	}

}

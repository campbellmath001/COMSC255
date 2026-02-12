import javax.swing.JOptionPane;

public class testEmployee {

	public static void main(String[] args) {
		int nW = Integer.parseInt(JOptionPane.showInputDialog("Enter number of workers: "));
		int nM = Integer.parseInt(JOptionPane.showInputDialog("Enter number of managers: "));
		int nE = Integer.parseInt(JOptionPane.showInputDialog("Enter number of executives: "));
		
		Employee[] employees = new Employee[(nW + nM + nE)];
		
		for(int i = 0; i < nW; i++) {
			employees[i] = Worker.queryUser();
		}
		
		
		for(int i = nW; i < nW + nM; i++) {
			employees[i] = Manager.queryUser();
		}
		
		
		for(int i = nW + nM; i < nW + nM + nE; i++) {
			employees[i] = Executive.queryUser();
		}
		
		//construct out string
		String out = "";
		
		for(Employee employee: employees) {
			out = out + "Name: " + employee.getName() + "\n";
			out = out + "Salary: " +  employee.getSalary() + "\n";
			
			if (employee instanceof Worker) {
				out = out + "Percent Bonus: " + ((Worker)employee).getPctBonus() + "\n";
			}
			
			out = out + "Bonus: " + employee.computeBonus() + "\n";
					
			if (employee instanceof Manager) {
				out = out + "Travel Expense: " + ((Manager)employee).getTravelExpense() + "\n";
			}
			
			if (employee instanceof Executive) {
				out = out + "Option Count: " + ((Executive)employee).getOptionsCount() + "\n";
			}
			
			out = out + "\n\n";
		}
		
		JOptionPane.showMessageDialog(null, out);
	}

}

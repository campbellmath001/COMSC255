import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Executive extends Manager {
	protected int optionsCount;
	
	public Executive(String name, double salary, double pctBonus, double travelExpense, int optionsCount) {
		super(name, salary, pctBonus, travelExpense);
		this.optionsCount = optionsCount;
	}
	
	public int getOptionsCount() {
		return optionsCount;
	}
	@Override
	public double computeBonus() {
		return ((salary*pctBonus) + 1000.00);
	}
	
	public static Executive queryUser() {
		String in = JOptionPane.showInputDialog("Enter Name, Salary, Bonus % as decimal, travel expense, number of options: ");
		
		StringTokenizer stk = new StringTokenizer(in, ",");
		
		String name = stk.nextToken().trim();
		
		double salary = Double.parseDouble(stk.nextToken().trim());
		
		double pctBonus = Double.parseDouble(stk.nextToken().trim());
		
		double travelExpense = Double.parseDouble(stk.nextToken().trim());
		
		int optionsCount = Integer.parseInt(stk.nextToken().trim());
		
		return (new Executive(name, salary, pctBonus, travelExpense, optionsCount));
	}

}

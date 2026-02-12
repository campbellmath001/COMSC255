import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Manager extends Worker {
	protected double travelExpense;
	
	public Manager(String name, double salary, double pctBonus, double travelExpense){
		super(name, salary, pctBonus);
		this.travelExpense = travelExpense;
	}
	
	public double getTravelExpense() {
		return travelExpense;
	}
	
	@Override
	public double computeBonus() {
		return ((salary*pctBonus) + 500.00);
	}
	
	public static Manager queryUser() {
		String in = JOptionPane.showInputDialog("Enter Name, Salary, Bonus % as decimal, travel expense: ");
		
		StringTokenizer stk = new StringTokenizer(in, ",");
		
		String name = stk.nextToken().trim();
		
		double salary = Double.parseDouble(stk.nextToken().trim());
		
		double pctBonus = Double.parseDouble(stk.nextToken().trim());
		
		double travelExpense = Double.parseDouble(stk.nextToken().trim());
		
		return (new Manager(name, salary, pctBonus, travelExpense));
	}
}

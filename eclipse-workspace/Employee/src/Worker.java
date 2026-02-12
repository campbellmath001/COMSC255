import java.util.StringTokenizer;

import javax.swing.JOptionPane;

public class Worker extends Employee {
	
	protected double pctBonus;
	
	public Worker(String name, double salary, double pctBonus) {
		super(name,salary);
		this.pctBonus = pctBonus;
	}
	
	public double getPctBonus() {
		return pctBonus;
	}
	
	@Override
	public double computeBonus() {
		return (salary*pctBonus);
	}

	public static Worker queryUser() {
		String in = JOptionPane.showInputDialog("Enter Name, Salary, Bonus % as decimal: ");
		
		StringTokenizer stk = new StringTokenizer(in, ",");
		
		String name = stk.nextToken().trim();
		
		double salary = Double.parseDouble(stk.nextToken().trim());
		
		double pctBonus = Double.parseDouble(stk.nextToken().trim());
		
		return (new Worker(name, salary, pctBonus));
		
	}
}

import javax.swing.JOptionPane;
public class Day {
	private int day;
	protected int month;
	protected int[] daysPerMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
	
	public Day() {
		super();  //call to Object constructor
		//query user
		month = Integer.parseInt(JOptionPane.showInputDialog("Enter month: "));
			
		day = Integer.parseInt(JOptionPane.showInputDialog("Enter Day: "));
		
	}
	public Day(int month, int day) {
		super();
		this.month = month;
		this.day = day;
	}
	
	public int findDayNum() {
		int dayNum = 0;
		
		for(int i = 0; i < month - 1; i++) {
			dayNum = dayNum + daysPerMonth[i];
		}
		
		dayNum = dayNum + day;
		
		return dayNum;	
	}
	
	public int getDay() {
		return day;
	}
	
	public int getMonth() {
		return month;
	}
	
	public boolean isValid() {
		return isValidDay(month, day);
	}
	
	//static interface
	//utility function to determine if input year is a leap year
	public static boolean isLeapYear(int year) {
		boolean result = false;
		if (year % 4 == 0) {
			//it is a leap year unless the year is divisible by 100 but not 400
			if ( ! ( (year % 100 == 0) && (year % 400 != 0) ) ) {
				//leap year
				result = true;
			}
		}
		
		return result;
	}
	//utility functions to test if a date is valid
	public static boolean isValidDay(int month, int day) {
		//allows for February 28 and 29
		boolean validMonth = false;
		boolean validDay = false;
		int[] _daysPerMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		
		if ((month > 0) && (month < 13)) {
			validMonth = true;
		}
		
		if (day > 0) {
			if(month != 2) {
				if (day <= _daysPerMonth[month - 1]) {
					validDay = true;
				}
			}
			if (month == 2) {
				if (day < 30) {
					validDay = true;
				}
			}
		}
		
		return (validDay && validMonth);
	}
	public static boolean isValidDay(int month, int day, int year) {
		boolean validMonth = false;
		boolean validDay = false;
		int[] _daysPerMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		
		if(isLeapYear(year)) {
			_daysPerMonth[1]++;
		}
		
		if ((month > 0) && (month < 13)) {
			validMonth = true;
		}
		
		if((day > 0) && (day <= _daysPerMonth[month - 1])) {
			validDay = true;
		}
		
		return (validDay && validMonth);
	}
	
	
}

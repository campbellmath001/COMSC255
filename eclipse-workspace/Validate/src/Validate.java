import javax.swing.JOptionPane;

@SuppressWarnings("serial")
public class Validate {

	public static void main(String[] args) {
		String id;
		String name;
		
		while (true) {
			id = JOptionPane.showInputDialog("Enter id: (0 to quit)");
			
			if (id.trim().equalsIgnoreCase("0")) {
				//exit from while
				JOptionPane.showMessageDialog(null, "good bye");
				return;
			}
			
			name = JOptionPane.showInputDialog("Name: ");
			
			try {
				validateId(id);
				JOptionPane.showMessageDialog(null, "Validated id: " + id);
				validateName(name);
				JOptionPane.showMessageDialog(null, "Validated Name: " + name);
				
			}
			catch(IdNotAWholeNumberException e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			} 
			catch (IdOutOfRangeException e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
			catch(NotAlphabeticException e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
			catch(NotSpecifiedExcpetion e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		}
	}
	
	public static void validateId(String id) throws IdNotAWholeNumberException, IdOutOfRangeException {
		try {
			int idInt = Integer.parseInt(id.trim());
			if(idInt < 1 || idInt > 999) {
				throw new IdOutOfRangeException();
			}
		}
		catch (NumberFormatException e) {
			throw new IdNotAWholeNumberException();
		}

	}
	
	public static void validateName(String name) throws NotAlphabeticException, NotSpecifiedExcpetion {
		if(name.isBlank()) {
			throw new NotSpecifiedExcpetion();
		}
		//String.matches(regular expression)
		if(!name.matches("[a-zA-Z]+")) {
			throw new NotAlphabeticException();
		}
	}
	
	//custom exceptions defined as subclasses
	//static because they do not refer to instance references
	static class IdNotAWholeNumberException extends Exception {
		public IdNotAWholeNumberException() {
			super("input id is not a whole number");
		}
	}
	
	static class IdOutOfRangeException extends Exception {
		public IdOutOfRangeException() {
			super("Input id is not in range 1 to 999");
		}
	}
	
	//a RuntimeExceptoin is unchecked
	static class NotSpecifiedExcpetion extends RuntimeException {
		public NotSpecifiedExcpetion() {
			super("Name not entered.");
		}
	}
	
	static class NotAlphabeticException extends RuntimeException {
		public NotAlphabeticException() {
			super("Enter Alphabetic characters only");
		}
	}
	
}

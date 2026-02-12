
@SuppressWarnings("serial")
public class Guess {
	private int guess = (int) (Math.floor(7*Math.random()) + 1);
	
	public void checkGuess(String userGuess) throws GuessNotWholeNumberException, GuessOutofRangeException, GuessTooBigException, GuessTooSmallException {
		int intGuess;
		
		try {
			intGuess = Integer.parseInt(userGuess.trim());
		}
		catch (NumberFormatException e) {
			throw new GuessNotWholeNumberException(userGuess.trim());
		}
		
		if (intGuess < 1 || intGuess > 7) {
			throw new GuessOutofRangeException(userGuess.trim());
		}
		
		if (intGuess < this.guess) {
			throw new GuessTooSmallException(userGuess.trim());
		}
		
		if (intGuess > this.guess) {
			throw new GuessTooBigException(userGuess.trim());
		}
		
	}
	
	//guess exception types
	
	public static class GuessNotWholeNumberException extends Exception {
		public GuessNotWholeNumberException(String guess) {
			super("Guess was not an integer! You guessed: " + guess);
		}
	}
	
	public static class GuessOutofRangeException extends Exception {
		public GuessOutofRangeException(String guess) {
			super("Guess should be between 1 and 7.  You guessed: " + guess);
		}
	}
	
	public static class GuessTooBigException extends Exception {
		public GuessTooBigException(String guess) {
			super("Guess was too big: " + guess);
		}
	}
	
	public static class GuessTooSmallException extends Exception {
		public GuessTooSmallException(String guess) {
			super("Guess was too small: " + guess);
		}
	}
}

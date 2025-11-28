public class User {
	private String UserName;
	private String Password;
	private int[] Books;

	public User(String UserName, String Password) {
		if (UserName == null || !UserName.matches("[A-Za-z0-9_]+"))
			throw new IllegalArgumentException("Invalid username: only letters, numbers and underscore allowed.");
		if (Password == null || !Password.matches("[A-Za-z0-9_]+"))
			throw new IllegalArgumentException("Invalid password: only letters, numbers and underscore allowed.");
		this.UserName = UserName;
		this.Password = Password;
		int[] array = { -1, -1, -1, -1, -1 };
		Books = array;
	}

	public User(String UserName, String Password, int[] Books) {
		this(UserName, Password);
		this.Books = Books;
	}

	public void setUserName(String UserName) {
		if (UserName == null || !UserName.matches("[A-Za-z0-9_]+"))
			throw new IllegalArgumentException("Invalid username: only letters, numbers and underscore allowed.");
		this.UserName = UserName;
	}

	public void setPassword(String Password) {
		if (Password == null || !Password.matches("[A-Za-z0-9_]+"))
			throw new IllegalArgumentException("Invalid password: only letters, numbers and underscore allowed.");
		this.Password = Password;
	}

	public String getUserName() {
		return this.UserName;
	}

	public String getPassword() {
		return this.Password;
	}

	public String getBooks() {
		String BookString = "";
		for (int BookID : Books)
			BookString += "," + BookID;
		return BookString;
	}

	public boolean addBook(int BookID) {
		for (int e : Books) {
			if (e == -1) {
				e = BookID;
				return true;
			}
		}
		return false;
	}

	public boolean returnBook(int BookID) {
		for (int e : Books) {
			if (e == BookID) {
				e = -1;
				return true;
			}
		}
		return false;
	}
}

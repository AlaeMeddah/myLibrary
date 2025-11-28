import java.util.Scanner;

public class Main {
	public Library myLibrary = new Library();
	public UserManager UserManager = new UserManager();
	public String line;
	public User User = null;
	public String Username;
	public String Password;
	public Scanner input = new Scanner(System.in);

	public void main() {
		while (true) {
			System.out.println("Commands : connect / adduser / exit");
			line = input.nextLine();
			if (line.equals("exit"))
				break;
			else if (line.equals("connect")) {
				connect();
			} else if (line.equals("adduser")) {
				addUser();
			} else {
				System.out.println("Command not regognised");
			}
			if (User != null) {
				System.out.println("You can now use the library");
				while (true) {
					System.out.println("Commands : list / search / borrow / return / give / disconnect");
					line = input.nextLine();
					if (line.equals("disconnect")) {
						System.out.println("You have succesfully disconnected from user " + User.getUserName());
						User = null;
						break;
					} else if (line.equals("list")) {
						myLibrary.list();
					} else if (line.equals("search")) {
						search();
					} else if (line.equals("borrow")) {
						borrow();
					} else if (line.equals("return")) {
						returnBook();
					} else if (line.equals("give")) {
						give();
					} else {
						System.out.println("Command not regognised");
					}
				}
			}
		}
		myLibrary.save();
		UserManager.save();
		input.close();
	}

	public void connect() {
		System.out.println("Username = ");
		Username = input.nextLine();
		System.out.println("Password = ");
		Password = input.nextLine();
		User = UserManager.connect(Username, Password);
	}

	public void addUser() {
		System.out.println("Username = ");
		Username = input.nextLine();
		System.out.println("Password = ");
		Password = input.nextLine();
		User = UserManager.addUser(Username, Password);
	}

	public void search() {

	}

	public void borrow() {

	}

	public void returnBook() {

	}

	public void give() {

	}
}

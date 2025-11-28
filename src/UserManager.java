import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;

public class UserManager {
	private User[] UserList;
	private String FileName = "files/Users.csv";
	private File myFile = new File(FileName);

	public UserManager() {
		this.UserList = new User[1024];
		load();
	}

	private void load() {
		try (BufferedReader br = new BufferedReader(new FileReader(myFile))) {
			String line;
			int index = 0;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(",");
				String UserName = parts[0];
				String Password = parts[1];
				int[] Books = new int[5];
				for (int i = 2; i < parts.length; i++)
					Books[i - 2] = Integer.parseInt(parts[i]);
				UserList[index++] = new User(UserName, Password, Books);
			}
		} catch (Exception e) {
			System.out.println("Error occured could not load the Userlist");
			System.err.println(e.getMessage());
		}
	}

	public void save() {
		try (FileWriter myWriter = new FileWriter(FileName)) {
			for (User e : UserList) {
				if (e == null)
					break;
				myWriter.write(e.getUserName() + "," + e.getPassword() + e.getBooks() + "\n");
			}
		} catch (Exception e) {
			System.out.println("Error occured could not save Userlist");
			System.err.println(e.getMessage());
		}
	}

	public User connect(String UserName, String Password) {
		for (User e : UserList) {
			if (e == null)
				break;
			if (e.getUserName().equals(UserName)) {
				if (e.getPassword().equals(Password)) {
					System.out.println("You succesfully connected to user " + UserName);
					return e;
				} else {
					System.out.println("Wrong password, could not connect to user " + UserName);
					return null;
				}
			}
		}
		System.out.println("No matching User found");
		return null;
	}

	public User disconnect() {
		return null;
	}

	public User addUser(String UserName, String Password) {
		int i = 0;
		for (User e : UserList) {
			if (e == null) {
				System.out.println("You succesfully connected to new user " + UserName);
				try {
					UserList[i] = new User(UserName, Password);
				} catch (IllegalArgumentException err) {
					System.out.println("Failed to create user: " + err.getMessage());
				}
				return UserList[i];
			}
			if (e.getUserName().equals(UserName)) {
				System.out.println("A User already has this Username");
				return null;
			}
			i++;
		}
		System.out.println("User list is full can't add more user");
		return null;
	}
}

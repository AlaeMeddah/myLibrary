import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;

public class Library {
	private Book[] Books;
	private String FileName = "files/Library.csv";
	private File myFile = new File(FileName);

	public Library() {
		this.Books = new Book[1024];
		load();
	}

	public void add(Book newBook) {
		for (int i = 0; i < 1024; i++) {
			if (Books[i] == null) {
				Books[i] = newBook;
				Books[i].setID(i);
				Books[i].setStatus(true);
				System.out.println("You have succesfully added a new book to the library");
				return;
			}
		}
		System.out.println("Library is full, can't add new books");
	};

	public void list() {
		boolean x = false;
		for (Book e : Books) {
			if (e != null) {
				e.display();
				x = true;
			}
		}
		if (!x)
			System.out.println("There are currently no books registed in the library");
	};

	public void search(String Title) {
		boolean x = false;
		for (Book e : Books) {
			if (e != null && e.getTitle().contains(Title)) {
				e.display();
				x = true;
			}
		}
		if (!x)
			System.out.println("There is no book cooresponding to " + Title + " registered");
	};

	public void search(int ID) {
		if (Books[ID] != null)
			Books[ID].display();
		else
			System.out.println("There is no book cooresponding to " + ID + " registered");
	};

	public void borrow(int ID) {
		if (Books[ID].getStatus()) {
			Books[ID].setStatus(false);
			System.out.println("You have succesfully borrowed the book");
		} else
			System.out.println("This book is currently borrowed, come back latter");
	};

	public void returning(int ID) {
		if (!Books[ID].getStatus()) {
			Books[ID].setStatus(true);
			System.out.println("You have succesfully returned the book");
		} else
			System.out.println("This book is not currently borrowed, check if you have the correct book");
	};

	private void load() {
		try (BufferedReader br = new BufferedReader(new FileReader(myFile))) {
			String line;
			int index = 0;
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
				int id = Integer.parseInt(parts[0]);
				String title = parts[1].replace("\"", "");
				String author = parts[2];
				boolean status = parts[3].contains("true");
				Books[index++] = new Book(id, title, author, status);
			}
		} catch (Exception e) {
			System.out.println("Error occured could not load the library");
			System.err.println(e.getMessage());
		}
	};

	public void save() {
		try (FileWriter myWriter = new FileWriter(FileName)) {
			for (Book e : Books) {
				if (e == null)
					break;
				myWriter.write(e.getID() + ",\"" + e.getTitle() + "\"," + e.getAuthor() + "," + e.getStatus() + "\n");
			}
		} catch (Exception e) {
			System.out.println("Error occured could not save library");
			System.err.println(e.getMessage());
		}
	};
}

public class Book {
	private int ID;
	private String Title;
	private String Author;
	private boolean Status;

	public Book(int ID, String Title, String Author, boolean Status) {
		this.ID = ID;
		this.Title = Title;
		this.Author = Author;
		this.Status = Status;
	}

	public Book(String Title, String Author) {
		this.Title = Title;
		this.Author = Author;
	}

	void setID(int ID) {
		this.ID = ID;
	}

	void setStatus(boolean Status) {
		this.Status = Status;
	}

	int getID() {
		return this.ID;
	}

	String getTitle() {
		return this.Title;
	}

	String getAuthor() {
		return this.Author;
	}

	boolean getStatus() {
		return this.Status;
	}

	void display() {
		String status;
		if (Status)
			status = "available";
		else
			status = "borrowed";
		System.out.println(ID + "_" + Title + " from " + Author + " is currently " + status);
	}
}

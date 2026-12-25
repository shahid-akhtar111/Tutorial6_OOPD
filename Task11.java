package Workshop_2;

public class Task11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Book b = new Book();

        b.read();
        b.write();

	}
}
interface Readable {
    void read();
}

interface Writable {
    void write();
}

class Book implements Readable, Writable {
    public void read() {
        System.out.println("Reading a book.");
    }

    public void write() {
        System.out.println("Writing a book.");
    }
}
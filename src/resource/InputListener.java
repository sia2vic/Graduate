package resource;

import java.util.Scanner;

public class InputListener {
	private String line;
	public static Scanner scanner = new Scanner(System.in);

	public String getIOStream() {
		line = scanner.nextLine();
		scanner.close();
		return line;
	}
}
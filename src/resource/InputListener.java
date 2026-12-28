package resource;

import java.util.Scanner;

public class InputListener {
	private String line;
	private static Scanner scanner = new Scanner(System.in);

	String getIOStream() {
		line = scanner.nextLine();
		scanner.close();
		return line;
	}
}
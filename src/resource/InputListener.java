package resource;

import java.util.Scanner;

public class InputListener {
	private String line;
	public static Scanner scanner = new Scanner(System.in);
	//メッセージがあれば上
	public String getIOStream(String msg) {
		System.out.println(msg);
		line = scanner.nextLine();
		scanner.close();
		return line;
	}
	public String getIOStream() {
		line = scanner.nextLine();
		scanner.close();
		return line;
	}
}
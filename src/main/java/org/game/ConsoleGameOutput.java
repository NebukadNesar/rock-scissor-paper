package org.game;

public class ConsoleGameOutput implements GameOutput {

	@Override
	public void printLine(String message) {
		System.out.println(message);
	}

	@Override
	public void printPrompt(String message) {
		System.out.print(message);
	}
}
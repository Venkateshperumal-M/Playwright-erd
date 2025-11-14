package collection;

public class RainbowConsole {
	public static void main(String[] args) throws InterruptedException {
        String[] colors = {
            "\u001B[31m", "\u001B[33m", "\u001B[32m",
            "\u001B[36m", "\u001B[34m", "\u001B[35m"
        };
        String reset = "\u001B[0m";

        while (true) {
            for (String color : colors) {
                System.out.print("\r" + color + "🌈 Rainbow Java Magic! " + reset);
                Thread.sleep(300);
            }
        }
    }
}

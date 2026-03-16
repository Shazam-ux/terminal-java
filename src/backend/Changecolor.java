package backend;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

public class Changecolor {
    public static void print(String text) {
        System.out.println(text);
    }

    public static void printRed(String text) {
        System.out.print(Ansi.ansi().fg(Ansi.Color.RED).a(text).reset());
    }

    public static void printGreen(String text) {
        System.out.print(Ansi.ansi().fg(Ansi.Color.GREEN).a(text).reset());
    }

    public static void printWhite(String text) {
        System.out.print(Ansi.ansi().fg(Ansi.Color.WHITE).a(text).reset());
    }

    public static void printlnRed(String text) {
        System.out.println(Ansi.ansi().fg(Ansi.Color.RED).a(text).reset());
    }

    public static void printlnGreen(String text) {
        System.out.println(Ansi.ansi().fg(Ansi.Color.GREEN).a(text).reset());
    }

    public static void printlnWhite(String text) {
        System.out.println(Ansi.ansi().fg(Ansi.Color.WHITE).a(text).reset());
    }
}

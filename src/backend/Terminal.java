package backend;

import org.fusesource.jansi.AnsiConsole;
import java.util.Scanner;

public class Terminal {
    public static String lerString(Scanner scanner) {
        while (true) {
            String text = scanner.nextLine();
            try {
                Integer.parseInt(text);
                Changecolor.printlnRed("Não existe comandos com números");
            } catch (NumberFormatException e) {
                return text;
            }
        }
    }

    public static void delay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        AnsiConsole.systemInstall();

        boolean continued = true;

        while (continued) {
            Changecolor.printlnGreen("\n\t####TERMINAL####\n\t");
            System.out.print("> Bem vindo ao terminal, Digite: \"h\" ou \"help\" para ver os comandos: ");
            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("exit") || command.equalsIgnoreCase("sair")) {
                Changecolor.printlnRed("Encerrando Terminal...");
                continued = false;
            } else if (command.equalsIgnoreCase("piada")) {
                Piadas.Piada(scanner);
                Piadas.addJoke(scanner);
            }

            if (command.equalsIgnoreCase("h") || command.equalsIgnoreCase("help")) {
                Help.showCommands();
                System.out.print("> ");
                String command2 = scanner.nextLine();

                if (command2.equalsIgnoreCase("piada")) {
                    Piadas.Piada(scanner);
                    Piadas.addJoke(scanner);
                } else if (command2.equalsIgnoreCase("sair") || command2.equalsIgnoreCase("exit")) {
                    Changecolor.printlnRed("Encerrando Terminal...");
                    continued = false;
                } else {
                    Changecolor.printlnRed("Esse comando não existe!");
                }
            }

        }

        AnsiConsole.systemUninstall();

    }
}
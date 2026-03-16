package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.FileInputStream;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Piadas {
    private static Properties props = new Properties();

    static {
        try {
            props.load(new FileInputStream("db.properties"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection connect() throws Exception {
        return DriverManager.getConnection(
                props.getProperty("db.url1"),
                props.getProperty("db.user"),
                props.getProperty("db.password"));
    }

    public static Connection conectar() throws Exception {
        return DriverManager.getConnection(
                props.getProperty("db.url2"),
                props.getProperty("db.user"),
                props.getProperty("db.password"));
    }

    public static void nerd() {
        try {
            Connection conn = Piadas.conectar();

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT piada FROM piadas WHERE tipo = 'Nerd' ORDER BY RAND() LIMIT 1");

            if (rs.next()) {
                System.out.print("> ");
                System.out.println(rs.getString("piada"));
                Terminal.delay(1500);
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void darkHumor() {
        try {
            Connection conn = Piadas.conectar();

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT piada FROM piadas WHERE tipo = 'Humor Negro' ORDER BY RAND() LIMIT 1");

            if (rs.next()) {
                System.out.print("> ");
                System.out.println(rs.getString("piada"));
                Terminal.delay(1500);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public static void noSense() {
        try {
            Connection conn = Piadas.conectar();

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT piada FROM piadas WHERE tipo = 'Sem Graça' ORDER BY RAND() LIMIT 1");

            if (rs.next()) {
                System.out.print("> ");
                System.out.println(rs.getString("piada"));
                Terminal.delay(1500);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Piada(Scanner scanner) {
        System.out.println("Deseja ver qual tipo de piada?");
        System.out.println("1 - Nerd");
        System.out.println("2 - Humor Negro");
        System.out.println("3 - Sem graça");

        String answer2 = scanner.nextLine();
        answer2 = answer2.toLowerCase().trim().replace("ç", "c");

        if (answer2.equalsIgnoreCase("1") || answer2.equalsIgnoreCase("nerd")) {
            Piadas.nerd();
            Terminal.delay(1000);
            System.out.println("BAZINGA!");
            Sound.tocar("assets/bazinga.wav");
        } else if (answer2.equalsIgnoreCase("2") || answer2.equalsIgnoreCase("humor negro")) {
            Piadas.darkHumor();
            System.out.println("BAZINGA!");
            Sound.tocar("assets/bazinga.wav");
        } else if (answer2.equalsIgnoreCase("3") || answer2.equalsIgnoreCase("sem graça")
                || answer2.equalsIgnoreCase("sem graca")) {
            Piadas.noSense();
            System.out.println("BAZINGA!");
            Sound.tocar("assets/bazinga.wav");
        } else {
            System.out.println("Não existe essa opção :(");
        }
    }

    public static void addJoke(Scanner scanner) {

        System.out.println("> Você também pode adicionar piadas, deseja adicionar? (S/N)");
        String answer = scanner.nextLine();

        if (answer.equalsIgnoreCase("n")) {
            return;
        } else {
            System.out.print("Digite o tipo da piada: ");
            String type = scanner.nextLine();
            System.out.print("Digite sua piada: ");
            String joke = scanner.nextLine();

            try {
                Connection conn = Piadas.connect();

                Statement stmt = conn.createStatement();

                stmt.executeUpdate(
                        "INSERT INTO sugestao_piada.sugestões (tipo, piada) VALUES ('" + type + "', '" + joke + "')");

            } catch (Exception e) {
                e.printStackTrace();
            }

            Changecolor.printlnGreen("Sugestão enviada!");
        }
    }
}

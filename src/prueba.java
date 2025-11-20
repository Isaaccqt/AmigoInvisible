import java.io.Console;

public class prueba {
    public static void main(String[] args) {
        Console c = System.console();
        if (c == null)
            throw new IllegalStateException("La hemos liado");
        String s = new String(c.readPassword("Password: "));
        System.out.println("\033[31mEl password es: " + s + "\033[0m");
    }
}

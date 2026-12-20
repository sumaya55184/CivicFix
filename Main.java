/*
 * CivicFix - Smart Civic Issue Reporting (console version, pure Java, no external library)
 * Run: javac *.java   then   java Main
 *
 * Demo logins:
 *   admin@civicfix.com    (admin)
 *   officer@civicfix.com  (department)
 *   rahim@mail.com        (citizen)
 *   sumaya@mail.com       (citizen, has a Resolved complaint waiting for feedback)
 */
public class Main {
    public static void main(String[] args) {
        new CivicFixApp().run();
    }
}

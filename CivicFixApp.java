import java.util.NoSuchElementException;

/** Start screen: register, login, and open the menu for the user's role. */
public class CivicFixApp {
    private final Database db = new Database();
    private final ReportService reports = new ReportService(db);
    private final InputHelper in = new InputHelper();
    private final StatusFlow statusFlow = new StatusFlow(db, reports, in);
    private String[] user = null; // {id, name, role}

    private void register() {
        String name = in.ask("Full name");
        String email = in.ask("Email");
        String nid = in.ask("NID number (10, 13 or 17 digits)");
        if (name.isEmpty() || !email.contains("@")) {
            System.out.println("Enter a name and a valid email.");
            return;
        }
        Result r = db.addUser(name, email, nid);
        System.out.println(r.ok ? "Registered! Now login with your email." : r.msg);
    }

    private boolean login() {
        String email = in.ask("Email");
        String[] row = null;
        for (String[] u : db.users) {
            if (u[2].equalsIgnoreCase(email)) {
                row = u;
                break;
            }
        }
        if (row == null) {
            System.out.println("No user found with that email.");
            return false;
        }
        user = new String[]{row[0], row[1], row[3]};
        System.out.println("Welcome, " + row[1] + " (" + row[3] + ")");
        return true;
    }

    public void run() {
        System.out.println("=== CivicFix: Report. Track. Resolve. ===");
        System.out.println("Demo logins: admin@civicfix.com | officer@civicfix.com | rahim@mail.com | sumaya@mail.com");
        boolean started = false;
        try {
            while (true) {
                System.out.println("\n1) Register  2) Login  0) Exit");
                String ch = in.ask("Choice");
                started = true;
                if (ch.equals("1")) {
                    register();
                } else if (ch.equals("2")) {
                    if (login()) {
                        String role = user[2];
                        if (role.equals("admin")) new AdminMenu(db, reports, in, statusFlow).run();
                        else if (role.equals("department")) new DepartmentMenu(db, reports, in, statusFlow).run();
                        else new CitizenMenu(db, reports, in).run(user);
                        user = null;
                    }
                } else if (ch.equals("0")) {
                    System.out.println("Bye!");
                    break;
                } else {
                    System.out.println("Invalid choice.");
                }
            }
        } catch (NoSuchElementException e) {
            if (!started) {
                System.out.println("\n\n(No keyboard input available on this compiler -> running the automatic demo.)");
                new DemoRunner(db, reports).run();
            } else {
                System.out.println("\nInput ended. Bye!");
            }
        }
    }
}

public class AdminMenu {
    private final Database db;
    private final ReportService reports;
    private final InputHelper in;
    private final StatusFlow statusFlow;

    public AdminMenu(Database db, ReportService reports, InputHelper in, StatusFlow statusFlow) {
        this.db = db;
        this.reports = reports;
        this.in = in;
        this.statusFlow = statusFlow;
    }

    public void run() {
        while (true) {
            System.out.println("\n--- ADMIN ---");
            System.out.println("1) Unresolved complaints  2) All complaints  3) Assign to department  4) Update status");
            System.out.println("5) Add category  6) Add department  7) Reports  8) Feedback");
            System.out.println("9) View all database tables  0) Logout");
            String ch = in.ask("Choice");
            if (ch.equals("1")) {
                reports.tracking("Unresolved complaints", db::isUnresolved);
            } else if (ch.equals("2")) {
                reports.tracking("All complaints", null);
            } else if (ch.equals("3")) {
                reports.tracking("Unresolved complaints", db::isUnresolved);
                reports.listDepartments();
                int cid = in.askInt("Complaint id");
                int did = in.askInt("Department id");
                System.out.println(db.assignComplaint(cid, did).msg);
            } else if (ch.equals("4")) {
                statusFlow.run();
            } else if (ch.equals("5")) {
                String name = in.ask("Category name");
                String desc = in.ask("Description");
                System.out.println(db.addCategory(name, desc).msg);
            } else if (ch.equals("6")) {
                String name = in.ask("Department name");
                String mail = in.ask("Contact email");
                System.out.println(db.addDepartment(name, mail).msg);
            } else if (ch.equals("7")) {
                reports.report();
            } else if (ch.equals("8")) {
                reports.showFeedback();
            } else if (ch.equals("9")) {
                reports.viewAllTables();
            } else if (ch.equals("0")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

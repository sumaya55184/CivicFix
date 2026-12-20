public class DepartmentMenu {
    private final Database db;
    private final ReportService reports;
    private final InputHelper in;
    private final StatusFlow statusFlow;

    public DepartmentMenu(Database db, ReportService reports, InputHelper in, StatusFlow statusFlow) {
        this.db = db;
        this.reports = reports;
        this.in = in;
        this.statusFlow = statusFlow;
    }

    public void run() {
        while (true) {
            System.out.println("\n--- DEPARTMENT ---");
            System.out.println("1) Unresolved complaints  2) Update status  0) Logout");
            String ch = in.ask("Choice");
            if (ch.equals("1")) reports.tracking("Unresolved complaints", db::isUnresolved);
            else if (ch.equals("2")) statusFlow.run();
            else if (ch.equals("0")) return;
            else System.out.println("Invalid choice.");
        }
    }
}

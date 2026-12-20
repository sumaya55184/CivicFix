/** Shared "update complaint status" screen used by the Admin and Department menus. */
public class StatusFlow {
    private final Database db;
    private final ReportService reports;
    private final InputHelper in;

    public StatusFlow(Database db, ReportService reports, InputHelper in) {
        this.db = db;
        this.reports = reports;
        this.in = in;
    }

    public void run() {
        reports.tracking("Unresolved complaints", db::isUnresolved);
        int cid = in.askInt("Complaint id");
        System.out.println("1) Pending  2) In Progress  3) Resolved");
        String idx = in.ask("New status");
        if (idx.equals("1") || idx.equals("2") || idx.equals("3"))
            System.out.println(db.setStatus(cid, Database.STATUSES[Integer.parseInt(idx) - 1]).msg);
        else
            System.out.println("Invalid status.");
    }
}

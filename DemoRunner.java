/** Automatic demo, used only when the compiler has no keyboard input. */
public class DemoRunner {
    private final Database db;
    private final ReportService reports;

    public DemoRunner(Database db, ReportService reports) {
        this.db = db;
        this.reports = reports;
    }

    private static void step(String text) {
        String line = "======================================================================";
        System.out.println("\n" + line + "\n" + text + "\n" + line);
    }

    public void run() {
        step("CIVICFIX AUTOMATIC DEMO - the 7 tables with sample data");
        reports.viewAllTables();

        step("STEP 1: A new citizen registers (with NID)");
        Result r = db.addUser("Demo Citizen", "demo@mail.com", "1234567890123");
        int uid = r.ok ? r.id : Integer.parseInt(Database.find(db.users, 2, "demo@mail.com")[0]);
        System.out.println("Citizen user_id = " + uid);

        step("STEP 2: Citizen submits a complaint (status starts as Pending)");
        final int cid = db.addComplaint(uid, 1, "Deep pothole near the campus gate").id;
        System.out.println("Complaint ID: " + cid);
        reports.tracking("Tracking", c -> c[0].equals("" + cid));

        step("STEP 3: Admin assigns it to 'Roads & Highways' -> In Progress");
        System.out.println(db.assignComplaint(cid, 1).msg);
        reports.tracking("Tracking", c -> c[0].equals("" + cid));

        step("STEP 4: Department marks the complaint Resolved");
        System.out.println(db.setStatus(cid, "Resolved").msg);
        reports.tracking("Tracking", c -> c[0].equals("" + cid));

        step("STEP 5: Citizen rates the fix");
        System.out.println(db.addFeedback(cid, uid, 5, "Fixed quickly, thank you!").msg);

        step("STEP 6: Reports (JOIN + GROUP BY)");
        reports.tracking("Unresolved complaints", db::isUnresolved);
        reports.report();
        reports.showFeedback();
        System.out.println("\nDemo finished.");
    }
}

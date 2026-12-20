public class CitizenMenu {
    private final Database db;
    private final ReportService reports;
    private final InputHelper in;

    public CitizenMenu(Database db, ReportService reports, InputHelper in) {
        this.db = db;
        this.reports = reports;
        this.in = in;
    }

    /** user = {id, name, role} */
    public void run(String[] user) {
        final String userId = user[0];
        int uid = Integer.parseInt(userId);
        while (true) {
            System.out.println("\n--- CITIZEN ---");
            System.out.println("1) Submit complaint  2) My complaints & status  3) Give feedback  0) Logout");
            String ch = in.ask("Choice");
            if (ch.equals("1")) {
                reports.listCategories();
                int cat = in.askInt("Category id");
                String title = in.ask("Complaint title");
                if (title.isEmpty()) {
                    System.out.println("Title cannot be empty.");
                    continue;
                }
                Result r = db.addComplaint(uid, cat, title);
                System.out.println(r.ok ? "Complaint submitted. Your complaint ID: " + r.id : r.msg);
            } else if (ch.equals("2")) {
                reports.tracking("My complaints", c -> c[1].equals(userId));
            } else if (ch.equals("3")) {
                int cid = in.askInt("Complaint id");
                int rating = in.askInt("Rating (1-5)");
                String comments = in.ask("Comments");
                System.out.println(db.addFeedback(cid, uid, rating, comments).msg);
            } else if (ch.equals("0")) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}

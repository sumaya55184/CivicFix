import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

/** All "SELECT / JOIN / GROUP BY" style views and reports. */
public class ReportService {
    private final Database db;

    public ReportService(Database db) {
        this.db = db;
    }

    /** Complaints with citizen, category, department and status (the JOIN query). */
    public void tracking(String title, Predicate<String[]> where) {
        List<String[]> rows = new ArrayList<>();
        for (String[] c : db.complaints) {
            if (where != null && !where.test(c)) continue;
            String dept = "Not assigned";
            String[] a = Database.find(db.assignments, 1, c[0]);
            if (a != null) dept = Database.find(db.departments, 0, a[2])[1];
            rows.add(new String[]{c[0], Database.find(db.users, 0, c[1])[1], c[3],
                    Database.find(db.categories, 0, c[2])[1], dept, db.statusOf(c[0]), c[4]});
        }
        ConsoleTable.show(title,
                new String[]{"ID", "Citizen", "Title", "Category", "Department", "Status", "Submitted"}, rows);
    }

    public void viewAllTables() {
        for (int i = 0; i < Database.TABLE_NAMES.length; i++)
            ConsoleTable.show("TABLE: " + Database.TABLE_NAMES[i], Database.TABLE_COLS[i], db.allTables.get(i));
    }

    public void listCategories() {
        ConsoleTable.show("Categories", new String[]{"ID", "Name", "Description"}, db.categories);
    }

    public void listDepartments() {
        ConsoleTable.show("Departments", new String[]{"ID", "Name", "Email"}, db.departments);
    }

    public void report() {
        // complaints by category (JOIN + GROUP BY)
        List<String[]> cats = new ArrayList<>(db.categories);
        cats.sort(Comparator.comparing((String[] r) -> r[1]));
        List<String[]> catRows = new ArrayList<>();
        for (String[] cat : cats) {
            int total = 0, pending = 0, inProgress = 0, resolved = 0;
            for (String[] c : db.complaints) {
                if (!c[2].equals(cat[0])) continue;
                total++;
                String s = db.statusOf(c[0]);
                if (s.equals("Pending")) pending++;
                else if (s.equals("In Progress")) inProgress++;
                else resolved++;
            }
            if (total == 0) continue;
            catRows.add(new String[]{cat[1], "" + total, "" + pending, "" + inProgress, "" + resolved});
        }
        catRows.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));
        ConsoleTable.show("Complaints by category (JOIN + GROUP BY)",
                new String[]{"Category", "Total", "Pending", "InProgress", "Resolved"}, catRows);

        // department workload & average rating
        List<String[]> depts = new ArrayList<>(db.departments);
        depts.sort(Comparator.comparing((String[] r) -> r[1]));
        List<String[]> depRows = new ArrayList<>();
        for (String[] d : depts) {
            int assigned = 0, n = 0, sum = 0;
            for (String[] a : db.assignments) {
                if (!a[2].equals(d[0])) continue;
                assigned++;
                for (String[] f : db.feedback)
                    if (f[1].equals(a[1])) {
                        n++;
                        sum += Integer.parseInt(f[3]);
                    }
            }
            String avg = n == 0 ? "" : "" + Math.round(sum * 100.0 / n) / 100.0;
            depRows.add(new String[]{d[1], "" + assigned, avg});
        }
        depRows.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));
        ConsoleTable.show("Department workload & average rating",
                new String[]{"Department", "Assigned", "AvgRating"}, depRows);
    }

    public void showFeedback() {
        List<String[]> rows = new ArrayList<>();
        for (String[] f : db.feedback)
            rows.add(new String[]{f[0], f[1], Database.find(db.users, 0, f[2])[1], f[3], f[4]});
        ConsoleTable.show("All feedback", new String[]{"ID", "Complaint", "Citizen", "Rating", "Comments"}, rows);
    }
}

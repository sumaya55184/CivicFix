import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** The 7 tables kept in memory, plus all data operations. */
public class Database {
    public static final String[] STATUSES = {"Pending", "In Progress", "Resolved"};

    public static final String[] TABLE_NAMES = {"users", "categories", "departments", "complaints",
            "assignments", "complaint_status", "feedback"};
    public static final String[][] TABLE_COLS = {
            {"user_id", "full_name", "email", "role", "nid"},
            {"category_id", "category_name", "description"},
            {"dept_id", "dept_name", "contact_email"},
            {"complaint_id", "user_id", "category_id", "title", "submitted_at"},
            {"assignment_id", "complaint_id", "dept_id", "assigned_at"},
            {"complaint_id", "status", "updated_at"},
            {"feedback_id", "complaint_id", "user_id", "rating", "comments"}};

    public final List<String[]> users = new ArrayList<>();
    public final List<String[]> categories = new ArrayList<>();
    public final List<String[]> departments = new ArrayList<>();
    public final List<String[]> complaints = new ArrayList<>();
    public final List<String[]> assignments = new ArrayList<>();
    public final List<String[]> statuses = new ArrayList<>();
    public final List<String[]> feedback = new ArrayList<>();
    public final List<List<String[]>> allTables = Arrays.asList(users, categories, departments,
            complaints, assignments, statuses, feedback);

    public Database() {
        seed();
    }

    public static String now() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public static String[] find(List<String[]> table, int col, String val) {
        for (String[] r : table) if (r[col].equals(val)) return r;
        return null;
    }

    public String statusOf(String complaintId) {
        return find(statuses, 0, complaintId)[1];
    }

    public boolean isUnresolved(String[] complaint) {
        return !statusOf(complaint[0]).equals("Resolved");
    }

    private void seed() {
        for (String[] u : SampleData.USERS)
            users.add(new String[]{"" + (users.size() + 1), u[0], u[1], u[2], u[3]});
        for (String[] c : SampleData.CATEGORIES)
            categories.add(new String[]{"" + (categories.size() + 1), c[0], c[1]});
        for (String[] d : SampleData.DEPARTMENTS)
            departments.add(new String[]{"" + (departments.size() + 1), d[0], d[1]});

        List<String[]> ids = new ArrayList<>(); // {complaint id, user id}
        for (String[] s : SampleData.COMPLAINTS) {
            String uid = find(users, 2, s[0])[0];
            String catId = find(categories, 1, s[1])[0];
            String cid = "" + (complaints.size() + 1);
            complaints.add(new String[]{cid, uid, catId, s[2], s[5]});
            statuses.add(new String[]{cid, s[3], s[5]});
            if (s[4] != null) {
                String did = find(departments, 1, s[4])[0];
                assignments.add(new String[]{"" + (assignments.size() + 1), cid, did, s[5]});
            }
            ids.add(new String[]{cid, uid});
        }
        for (String[] f : SampleData.FEEDBACK) {
            String[] ref = ids.get(Integer.parseInt(f[0]));
            feedback.add(new String[]{"" + (feedback.size() + 1), ref[0], ref[1], f[1], f[2]});
        }
    }

    // ------------------------------------------------------------ data operations
    public Result addUser(String name, String email, String nid) {
        if (!nid.matches("\\d{10}|\\d{13}|\\d{17}"))
            return new Result(false, "Invalid NID. It must be 10, 13 or 17 digits.", 0);
        if (find(users, 4, nid) != null) return new Result(false, "That NID is already registered.", 0);
        if (find(users, 2, email) != null) return new Result(false, "That email is already registered.", 0);
        String id = "" + (users.size() + 1);
        users.add(new String[]{id, name, email, "citizen", nid});
        return new Result(true, "", Integer.parseInt(id));
    }

    public Result addComplaint(int userId, int categoryId, String title) {
        if (find(categories, 0, "" + categoryId) == null)
            return new Result(false, "Could not submit: invalid category id.", 0);
        String cid = "" + (complaints.size() + 1);
        String t = now();
        complaints.add(new String[]{cid, "" + userId, "" + categoryId, title, t});
        statuses.add(new String[]{cid, "Pending", t});
        return new Result(true, "", Integer.parseInt(cid));
    }

    public Result assignComplaint(int cid, int deptId) {
        if (find(complaints, 0, "" + cid) == null) return new Result(false, "Complaint not found.", 0);
        if (find(departments, 0, "" + deptId) == null) return new Result(false, "Department not found.", 0);
        String[] a = find(assignments, 1, "" + cid);
        if (a != null) {
            a[2] = "" + deptId;
            a[3] = now();
        } else {
            assignments.add(new String[]{"" + (assignments.size() + 1), "" + cid, "" + deptId, now()});
        }
        String[] s = find(statuses, 0, "" + cid);
        if (s[1].equals("Pending")) {
            s[1] = "In Progress";
            s[2] = now();
        }
        return new Result(true, "Assigned. Status is now In Progress.", 0);
    }

    public Result setStatus(int cid, String status) {
        if (!Arrays.asList(STATUSES).contains(status)) return new Result(false, "Invalid status.", 0);
        String[] s = find(statuses, 0, "" + cid);
        if (s == null) return new Result(false, "Complaint not found.", 0);
        s[1] = status;
        s[2] = now();
        return new Result(true, "Status updated to " + status + ".", 0);
    }

    public Result addFeedback(int cid, int userId, int rating, String comments) {
        String[] c = find(complaints, 0, "" + cid);
        if (c == null || !c[1].equals("" + userId) || !statusOf("" + cid).equals("Resolved"))
            return new Result(false, "You can rate only your own RESOLVED complaints.", 0);
        for (String[] f : feedback)
            if (f[1].equals("" + cid) && f[2].equals("" + userId))
                return new Result(false, "You already gave feedback for this complaint.", 0);
        if (rating < 1 || rating > 5) return new Result(false, "Rating must be between 1 and 5.", 0);
        feedback.add(new String[]{"" + (feedback.size() + 1), "" + cid, "" + userId, "" + rating, comments});
        return new Result(true, "Thanks for your feedback!", 0);
    }

    public Result addCategory(String name, String desc) {
        if (name.isEmpty() || find(categories, 1, name) != null)
            return new Result(false, "Category name is empty or already exists.", 0);
        categories.add(new String[]{"" + (categories.size() + 1), name, desc});
        return new Result(true, "Category added.", 0);
    }

    public Result addDepartment(String name, String email) {
        if (name.isEmpty() || find(departments, 1, name) != null)
            return new Result(false, "Department name is empty or already exists.", 0);
        departments.add(new String[]{"" + (departments.size() + 1), name, email});
        return new Result(true, "Department added.", 0);
    }
}

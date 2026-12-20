import java.util.List;

/** Prints rows as a neat text table. */
public class ConsoleTable {
    public static void show(String title, String[] cols, List<String[]> data) {
        int n = cols.length;
        int[] w = new int[n];
        for (int i = 0; i < n; i++) {
            w[i] = cols[i].length();
            for (String[] r : data) w[i] = Math.max(w[i], r[i].length());
            w[i] = Math.min(34, w[i]);
        }
        System.out.println("\n[" + title + "]");
        System.out.println(fmt(cols, w));
        StringBuilder sep = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sep.append("-+-");
            for (int k = 0; k < w[i]; k++) sep.append('-');
        }
        System.out.println(sep);
        for (String[] r : data) System.out.println(fmt(r, w));
        System.out.println("(" + data.size() + " row" + (data.size() != 1 ? "s" : "") + ")");
    }

    private static String fmt(String[] vals, int[] w) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vals.length; i++) {
            String v = vals[i];
            if (v.length() > w[i]) v = v.substring(0, w[i] - 1) + "~";
            if (i > 0) sb.append(" | ");
            sb.append(v);
            for (int k = v.length(); k < w[i]; k++) sb.append(' ');
        }
        return sb.toString();
    }
}

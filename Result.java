/** Result of a data operation: success flag, message and (optional) new id. */
public class Result {
    public final boolean ok;
    public final String msg;
    public final int id;

    public Result(boolean ok, String msg, int id) {
        this.ok = ok;
        this.msg = msg;
        this.id = id;
    }
}

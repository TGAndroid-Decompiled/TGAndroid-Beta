package defpackage;
public final class xqe extends RuntimeException {
    public xqe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}

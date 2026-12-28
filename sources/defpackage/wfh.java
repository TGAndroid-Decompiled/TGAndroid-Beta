package defpackage;
public final class wfh extends RuntimeException {
    public wfh() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}

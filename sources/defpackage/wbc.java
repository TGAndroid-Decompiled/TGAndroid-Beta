package defpackage;
public final class wbc extends RuntimeException {
    public wbc() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}

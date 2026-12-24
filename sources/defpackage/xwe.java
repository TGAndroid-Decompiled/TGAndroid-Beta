package defpackage;
public final class xwe extends RuntimeException {
    public xwe() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}

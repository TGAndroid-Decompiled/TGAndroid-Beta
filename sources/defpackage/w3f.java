package defpackage;
public final class w3f extends RuntimeException {
    public w3f() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }
}

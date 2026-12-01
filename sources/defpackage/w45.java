package defpackage;
public final class w45 implements Runnable {
    public final byte a;
    public final ihc b;
    public final Exception c;

    public w45(ihc ihcVar, Exception exc, byte b) {
        this.a = b;
        this.b = ihcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        ihc ihcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ihcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ihcVar.a(null, str);
                return;
            case 2:
                ihcVar.a(null, exc.getMessage());
                return;
            default:
                ihcVar.a(null, exc.getMessage());
                return;
        }
    }
}

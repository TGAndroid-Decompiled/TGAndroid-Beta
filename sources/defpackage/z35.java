package defpackage;
public final class z35 implements Runnable {
    public final byte a;
    public final ggc b;
    public final Exception c;

    public z35(ggc ggcVar, Exception exc, byte b) {
        this.a = b;
        this.b = ggcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ggcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ggcVar.a(null, str);
                return;
            case 2:
                ggcVar.a(null, exc.getMessage());
                return;
            default:
                ggcVar.a(null, exc.getMessage());
                return;
        }
    }
}

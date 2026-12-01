package defpackage;
public final class x45 implements Runnable {
    public final byte a;
    public final lhc b;
    public final Exception c;

    public x45(lhc lhcVar, Exception exc, byte b) {
        this.a = b;
        this.b = lhcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                lhcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                lhcVar.a(null, str);
                return;
            case 2:
                lhcVar.a(null, exc.getMessage());
                return;
            default:
                lhcVar.a(null, exc.getMessage());
                return;
        }
    }
}

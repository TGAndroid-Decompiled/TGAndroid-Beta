package defpackage;
public final class yd5 implements Runnable {
    public final byte a;
    public final vwc b;
    public final Exception c;

    public yd5(vwc vwcVar, Exception exc, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vwcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                vwcVar.a(null, str);
                return;
            case 2:
                vwcVar.a(null, exc.getMessage());
                return;
            default:
                vwcVar.a(null, exc.getMessage());
                return;
        }
    }
}

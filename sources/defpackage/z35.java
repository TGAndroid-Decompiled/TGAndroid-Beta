package defpackage;
public final class z35 implements Runnable {
    public final byte a;
    public final kfc b;
    public final Exception c;

    public z35(kfc kfcVar, Exception exc, byte b) {
        this.a = b;
        this.b = kfcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                kfcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                kfcVar.a(null, str);
                return;
            case 2:
                kfcVar.a(null, exc.getMessage());
                return;
            default:
                kfcVar.a(null, exc.getMessage());
                return;
        }
    }
}

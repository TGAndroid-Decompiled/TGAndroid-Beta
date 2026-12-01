package defpackage;
public final class w45 implements Runnable {
    public final byte a;
    public final ohc b;
    public final Exception c;

    public w45(ohc ohcVar, Exception exc, byte b) {
        this.a = b;
        this.b = ohcVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ohcVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                ohcVar.a(null, str);
                return;
            case 2:
                ohcVar.a(null, exc.getMessage());
                return;
            default:
                ohcVar.a(null, exc.getMessage());
                return;
        }
    }
}

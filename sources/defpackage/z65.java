package defpackage;
public final class z65 implements Runnable {
    public final byte a;
    public final rjf b;
    public final Exception c;

    public z65(rjf rjfVar, Exception exc, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "NULL_ERROR";
        Exception exc = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                rjfVar.a(null, str);
                return;
            case 1:
                if (exc.getMessage() != null) {
                    str = exc.getMessage();
                }
                rjfVar.a(null, str);
                return;
            case 2:
                rjfVar.a(null, exc.getMessage());
                return;
            default:
                rjfVar.a(null, exc.getMessage());
                return;
        }
    }
}

package defpackage;
public final class y78 implements Runnable {
    public final byte a;
    public final a88 b;
    public final cz c;

    public y78(a88 a88Var, cz czVar, byte b) {
        this.a = b;
        this.b = a88Var;
        this.c = czVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz czVar = this.c;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.p(czVar, true);
                return;
            default:
                a88Var.f.f(new y78(a88Var, czVar, (byte) 0));
                return;
        }
    }
}

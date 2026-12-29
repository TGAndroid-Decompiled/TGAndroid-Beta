package defpackage;
public final class x78 implements Runnable {
    public final byte a;
    public final a88 b;

    public x78(a88 a88Var, byte b) {
        this.a = b;
        this.b = a88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a88 a88Var = this.b;
        switch (b) {
            case 0:
                a88Var.c = null;
                v87 v87Var = a88Var.a;
                if (v87Var != null) {
                    v87Var.b0();
                    return;
                }
                return;
            default:
                a88Var.b();
                return;
        }
    }
}

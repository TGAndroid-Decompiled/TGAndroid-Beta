package defpackage;
public final class x48 implements Runnable {
    public final byte a;
    public final s58 b;
    public final oy9 c;

    public x48(s58 s58Var, oy9 oy9Var, byte b) {
        this.a = b;
        this.b = s58Var;
        this.c = oy9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oy9 oy9Var = this.c;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.x0(oy9Var, true);
                return;
            default:
                s58Var.v0(oy9Var);
                return;
        }
    }
}

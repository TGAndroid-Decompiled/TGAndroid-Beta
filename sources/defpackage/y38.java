package defpackage;
public final class y38 implements Runnable {
    public final byte a;
    public final a48 b;
    public final jy c;

    public y38(a48 a48Var, jy jyVar, byte b) {
        this.a = b;
        this.b = a48Var;
        this.c = jyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy jyVar = this.c;
        a48 a48Var = this.b;
        switch (b) {
            case 0:
                a48Var.p(jyVar, true);
                return;
            default:
                a48Var.f.f(new y38(a48Var, jyVar, (byte) 0));
                return;
        }
    }
}

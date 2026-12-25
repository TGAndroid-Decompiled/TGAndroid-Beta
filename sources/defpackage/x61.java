package defpackage;
public final class x61 implements Runnable {
    public final byte a;
    public final e71 b;

    public x61(e71 e71Var, byte b) {
        this.a = b;
        this.b = e71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e71 e71Var = this.b;
        switch (b) {
            case 0:
                e71Var.q0();
                return;
            case 1:
                e71Var.v0();
                return;
            default:
                x61 x61Var = e71Var.e;
                cn.r(x61Var);
                cn.h3(x61Var, 5000L);
                return;
        }
    }
}

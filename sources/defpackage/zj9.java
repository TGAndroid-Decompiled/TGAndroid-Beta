package defpackage;
public final class zj9 implements Runnable {
    public final byte a;
    public final ck9 b;

    public zj9(ck9 ck9Var, byte b) {
        this.a = b;
        this.b = ck9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ck9 ck9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ck9Var.c;
                if (!vj9Var.k.isEmpty()) {
                    vj9Var.k.clear();
                    vj9Var.p();
                    return;
                }
                return;
            case 1:
                vj9 vj9Var2 = ck9Var.c;
                if (!vj9Var2.l.isEmpty()) {
                    vj9Var2.l.clear();
                    vj9Var2.p();
                    return;
                }
                return;
            case 2:
                vj9 vj9Var3 = ck9Var.c;
                if (!vj9Var3.m.isEmpty()) {
                    vj9Var3.m.clear();
                    vj9Var3.p();
                    return;
                }
                return;
            case 3:
                ck9Var.c.t(uj9.a);
                return;
            case 4:
                ck9Var.c.t(uj9.b);
                return;
            default:
                ck9Var.c.t(uj9.c);
                return;
        }
    }
}

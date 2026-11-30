package defpackage;
public final class zg9 implements Runnable {
    public final byte a;
    public final ch9 b;

    public zg9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = ch9Var.c;
                if (!vg9Var.k.isEmpty()) {
                    vg9Var.k.clear();
                    vg9Var.p();
                    return;
                }
                return;
            case 1:
                vg9 vg9Var2 = ch9Var.c;
                if (!vg9Var2.l.isEmpty()) {
                    vg9Var2.l.clear();
                    vg9Var2.p();
                    return;
                }
                return;
            case 2:
                vg9 vg9Var3 = ch9Var.c;
                if (!vg9Var3.m.isEmpty()) {
                    vg9Var3.m.clear();
                    vg9Var3.p();
                    return;
                }
                return;
            case 3:
                ch9Var.c.t(ug9.a);
                return;
            case 4:
                ch9Var.c.t(ug9.b);
                return;
            default:
                ch9Var.c.t(ug9.c);
                return;
        }
    }
}

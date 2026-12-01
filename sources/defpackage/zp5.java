package defpackage;
public final class zp5 implements Runnable {
    public final byte a;
    public final cq5 b;

    public zp5(cq5 cq5Var, byte b) {
        this.a = b;
        this.b = cq5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cq5 cq5Var = this.b;
        switch (b) {
            case 0:
                hq5 hq5Var = cq5Var.h;
                ThreadLocal threadLocal = hq5.I;
                hq5Var.Q(true);
                return;
            case 1:
                cq5Var.h.u.remove(cq5Var.a.e);
                gl.d3(new zp5(cq5Var, (byte) 3));
                return;
            case 2:
                hq5 hq5Var2 = cq5Var.h;
                ThreadLocal threadLocal2 = hq5.I;
                hq5Var2.Q(true);
                return;
            default:
                vp5 vp5Var = cq5Var.a;
                or7.f(vp5Var.o).k(144, vp5Var.e, 1);
                return;
        }
    }
}

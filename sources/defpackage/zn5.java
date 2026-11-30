package defpackage;
public final class zn5 implements Runnable {
    public final byte a;
    public final co5 b;

    public zn5(co5 co5Var, byte b) {
        this.a = b;
        this.b = co5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co5 co5Var = this.b;
        switch (b) {
            case 0:
                ho5 ho5Var = co5Var.h;
                ThreadLocal threadLocal = ho5.I;
                ho5Var.Q(true);
                return;
            case 1:
                co5Var.h.u.remove(co5Var.a.e);
                gl.d3(new zn5(co5Var, (byte) 3));
                return;
            case 2:
                ho5 ho5Var2 = co5Var.h;
                ThreadLocal threadLocal2 = ho5.I;
                ho5Var2.Q(true);
                return;
            default:
                vn5 vn5Var = co5Var.a;
                ep7.f(vn5Var.o).k(144, vn5Var.e, 1);
                return;
        }
    }
}

package defpackage;
public final class xt5 implements Runnable {
    public final byte a;
    public final au5 b;

    public xt5(au5 au5Var, byte b) {
        this.a = b;
        this.b = au5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        au5 au5Var = this.b;
        switch (b) {
            case 0:
                fu5 fu5Var = au5Var.h;
                ThreadLocal threadLocal = fu5.I;
                fu5Var.R(true);
                return;
            case 1:
                au5Var.h.u.remove(au5Var.a.e);
                bm.g3(new xt5(au5Var, (byte) 3));
                return;
            case 2:
                fu5 fu5Var2 = au5Var.h;
                ThreadLocal threadLocal2 = fu5.I;
                fu5Var2.R(true);
                return;
            default:
                tt5 tt5Var = au5Var.a;
                xw7.f(tt5Var.o).k(146, tt5Var.e, 1);
                return;
        }
    }
}

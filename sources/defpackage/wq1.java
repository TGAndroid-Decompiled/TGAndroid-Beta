package defpackage;
public final class wq1 implements Runnable {
    public final byte a;
    public final d76 b;

    public wq1(d76 d76Var, byte b) {
        this.a = b;
        this.b = d76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d76 d76Var = this.b;
        switch (b) {
            case 0:
                d76Var.s();
                return;
            case 1:
                d76Var.s();
                return;
            case 2:
                d76Var.I0 = false;
                Runnable runnable = d76Var.p;
                if (runnable != null) {
                    d76Var.p = null;
                    runnable.run();
                    return;
                }
                return;
            case 3:
                d76Var.s();
                return;
            case 4:
                w66 w66Var = d76Var.m;
                if (w66Var != null) {
                    cn.x1(w66Var.getContentView());
                    return;
                }
                return;
            case 5:
                w66 w66Var2 = d76Var.m;
                if (w66Var2 != null) {
                    cn.x1(w66Var2.getContentView());
                    return;
                }
                return;
            case 6:
                w66 w66Var3 = d76Var.m;
                if (w66Var3 != null) {
                    cn.x1(w66Var3.getContentView());
                    return;
                }
                return;
            case 7:
                d76Var.s();
                return;
            case 8:
                d76Var.s();
                return;
            default:
                d76Var.v();
                return;
        }
    }
}

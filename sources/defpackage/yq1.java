package defpackage;
public final class yq1 implements Runnable {
    public final byte a;
    public final g76 b;

    public yq1(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.s();
                return;
            case 1:
                g76Var.s();
                return;
            case 2:
                g76Var.s();
                return;
            case 3:
                z66 z66Var = g76Var.m;
                if (z66Var != null) {
                    cn.x1(z66Var.getContentView());
                    return;
                }
                return;
            case 4:
                z66 z66Var2 = g76Var.m;
                if (z66Var2 != null) {
                    cn.x1(z66Var2.getContentView());
                    return;
                }
                return;
            case 5:
                z66 z66Var3 = g76Var.m;
                if (z66Var3 != null) {
                    cn.x1(z66Var3.getContentView());
                    return;
                }
                return;
            case 6:
                g76Var.s();
                return;
            case 7:
                g76Var.s();
                return;
            default:
                g76Var.v();
                return;
        }
    }
}

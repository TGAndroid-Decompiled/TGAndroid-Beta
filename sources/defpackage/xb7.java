package defpackage;
public final class xb7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final t54 c;

    public xb7(fg7 fg7Var, t54 t54Var, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = t54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t54 t54Var = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fl6 fl6Var = t54Var.c;
                int m = fl6Var.m();
                for (int i = 0; i < m; i++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(fl6Var.j(i)), fl6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                fl6 fl6Var2 = t54Var.c;
                int m2 = fl6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(fl6Var2.j(i2)), fl6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                fl6 fl6Var3 = t54Var.c;
                if (!fl6Var3.i()) {
                    int m3 = fl6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        fg7Var.getNotificationCenter().k(1, Long.valueOf(fl6Var3.j(i3)), fl6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}

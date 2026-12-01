package defpackage;
public final class xb7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final u54 c;

    public xb7(fg7 fg7Var, u54 u54Var, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = u54Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u54 u54Var = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                gl6 gl6Var = u54Var.c;
                int m = gl6Var.m();
                for (int i = 0; i < m; i++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(gl6Var.j(i)), gl6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                gl6 gl6Var2 = u54Var.c;
                int m2 = gl6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    fg7Var.getNotificationCenter().k(50, Long.valueOf(gl6Var2.j(i2)), gl6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                gl6 gl6Var3 = u54Var.c;
                if (!gl6Var3.i()) {
                    int m3 = gl6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        fg7Var.getNotificationCenter().k(1, Long.valueOf(gl6Var3.j(i3)), gl6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}

package defpackage;
public final class wa7 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final y44 c;

    public wa7(ef7 ef7Var, y44 y44Var, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = y44Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y44 y44Var = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ik6 ik6Var = y44Var.c;
                int m = ik6Var.m();
                for (int i = 0; i < m; i++) {
                    ef7Var.getNotificationCenter().k(50, Long.valueOf(ik6Var.j(i)), ik6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                ik6 ik6Var2 = y44Var.c;
                int m2 = ik6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    ef7Var.getNotificationCenter().k(50, Long.valueOf(ik6Var2.j(i2)), ik6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                ik6 ik6Var3 = y44Var.c;
                if (!ik6Var3.i()) {
                    int m3 = ik6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        ef7Var.getNotificationCenter().k(1, Long.valueOf(ik6Var3.j(i3)), ik6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}

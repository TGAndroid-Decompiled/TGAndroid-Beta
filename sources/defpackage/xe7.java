package defpackage;
public final class xe7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final w64 c;

    public xe7(xi7 xi7Var, w64 w64Var, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = w64Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w64 w64Var = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                wn6 wn6Var = w64Var.c;
                int m = wn6Var.m();
                for (int i = 0; i < m; i++) {
                    xi7Var.getNotificationCenter().k(52, Long.valueOf(wn6Var.j(i)), wn6Var.n(i), Boolean.FALSE);
                }
                return;
            case 1:
                wn6 wn6Var2 = w64Var.c;
                int m2 = wn6Var2.m();
                for (int i2 = 0; i2 < m2; i2++) {
                    xi7Var.getNotificationCenter().k(52, Long.valueOf(wn6Var2.j(i2)), wn6Var2.n(i2), Boolean.FALSE);
                }
                return;
            default:
                wn6 wn6Var3 = w64Var.c;
                if (!wn6Var3.i()) {
                    int m3 = wn6Var3.m();
                    for (int i3 = 0; i3 < m3; i3++) {
                        xi7Var.getNotificationCenter().k(1, Long.valueOf(wn6Var3.j(i3)), wn6Var3.n(i3), Boolean.FALSE, 0);
                    }
                    return;
                }
                return;
        }
    }
}

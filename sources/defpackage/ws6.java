package defpackage;
public final class ws6 implements Runnable {
    public final byte a;
    public final ys6 b;
    public final int c;

    public ws6(ys6 ys6Var, int i, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                try {
                    ys6Var.b.q(i);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                try {
                    ys6Var.b.q(i);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    ys6Var.b.q(i);
                    return;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            default:
                try {
                    ys6Var.b.q(i);
                    return;
                } catch (Exception e4) {
                    if4.g(e4, true);
                    return;
                }
        }
    }
}

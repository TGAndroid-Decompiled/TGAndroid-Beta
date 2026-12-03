package defpackage;
public final class xt6 implements Runnable {
    public final byte a;
    public final iw6 b;
    public final boolean c;
    public final int d;

    public xt6(iw6 iw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                iw6Var.x0[z ? 1 : 0] = false;
                iw6Var.y0[z ? 1 : 0] = true;
                iw6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

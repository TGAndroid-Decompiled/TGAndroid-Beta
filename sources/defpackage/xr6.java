package defpackage;
public final class xr6 implements Runnable {
    public final byte a;
    public final iu6 b;
    public final boolean c;
    public final int d;

    public xr6(iu6 iu6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                iu6Var.x0[z ? 1 : 0] = false;
                iu6Var.y0[z ? 1 : 0] = true;
                iu6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

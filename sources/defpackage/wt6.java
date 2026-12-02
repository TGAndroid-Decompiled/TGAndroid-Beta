package defpackage;
public final class wt6 implements Runnable {
    public final byte a;
    public final hw6 b;
    public final boolean c;
    public final int d;

    public wt6(hw6 hw6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = z;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.r0[z ? 1 : 0] = i;
                return;
            default:
                hw6Var.x0[z ? 1 : 0] = false;
                hw6Var.y0[z ? 1 : 0] = true;
                hw6Var.r0[z ? 1 : 0] = i;
                return;
        }
    }
}

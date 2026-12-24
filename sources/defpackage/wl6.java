package defpackage;
public final class wl6 implements Runnable {
    public final byte a = 1;
    public final cp6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public wl6(cp6 cp6Var, int i, boolean z, boolean z2) {
        this.b = cp6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.V1(z3, z2, z);
                return;
            default:
                boolean z4 = cp6Var.K;
                cp6Var.K = z3;
                cp6Var.V1(z2, z, true);
                cp6Var.K = z4;
                return;
        }
    }

    public wl6(cp6 cp6Var, boolean z, boolean z2, boolean z3) {
        this.b = cp6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}

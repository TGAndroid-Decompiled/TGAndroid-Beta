package defpackage;
public final class yr6 implements Runnable {
    public final byte a = 1;
    public final ev6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public yr6(ev6 ev6Var, int i, boolean z, boolean z2) {
        this.b = ev6Var;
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
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                ev6Var.c2(z3, z2, z);
                return;
            default:
                boolean z4 = ev6Var.N;
                ev6Var.N = z3;
                ev6Var.c2(z2, z, true);
                ev6Var.N = z4;
                return;
        }
    }

    public yr6(ev6 ev6Var, boolean z, boolean z2, boolean z3) {
        this.b = ev6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}

package defpackage;
public final class xs1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final bl9 e;
    public final float f;
    public final float h;
    public final pl9 n;
    public final qh7 r;
    public final wx1 s;

    public xs1(wx1 wx1Var, boolean z, boolean z2, int i, boolean z3, bl9 bl9Var, float f, float f2, pl9 pl9Var, qh7 qh7Var) {
        this.s = wx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = bl9Var;
        this.f = f;
        this.h = f2;
        this.n = pl9Var;
        this.r = qh7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            wx1 wx1Var = this.s;
            if (wx1Var.rd != null) {
                wx1Var.rd = null;
                if (this.b) {
                    wx1Var.F6(new ws1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    wx1Var.F6(new bl1(this, this.r, (byte) 21));
                }
                wx1Var.S5(true);
            }
        }
    }
}

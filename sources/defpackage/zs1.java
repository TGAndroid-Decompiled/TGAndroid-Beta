package defpackage;
public final class zs1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final bm9 e;
    public final float f;
    public final float h;
    public final pm9 n;
    public final fi7 r;
    public final yx1 s;

    public zs1(yx1 yx1Var, boolean z, boolean z2, int i, boolean z3, bm9 bm9Var, float f, float f2, pm9 pm9Var, fi7 fi7Var) {
        this.s = yx1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = bm9Var;
        this.f = f;
        this.h = f2;
        this.n = pm9Var;
        this.r = fi7Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            yx1 yx1Var = this.s;
            if (yx1Var.rd != null) {
                yx1Var.rd = null;
                if (this.b) {
                    yx1Var.F6(new ys1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    yx1Var.F6(new dl1(this, this.r, (byte) 21));
                }
                yx1Var.S5(true);
            }
        }
    }
}

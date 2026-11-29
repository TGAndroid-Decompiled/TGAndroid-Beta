package defpackage;
public final class yq1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final x69 e;
    public final float f;
    public final float h;
    public final l79 n;
    public final s67 r;
    public final zv1 s;

    public yq1(zv1 zv1Var, boolean z, boolean z2, int i, boolean z3, x69 x69Var, float f, float f2, l79 l79Var, s67 s67Var) {
        this.s = zv1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = x69Var;
        this.f = f;
        this.h = f2;
        this.n = l79Var;
        this.r = s67Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            zv1 zv1Var = this.s;
            if (zv1Var.ad != null) {
                zv1Var.ad = null;
                if (this.b) {
                    zv1Var.z6(new xq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    zv1Var.z6(new vj1(this, this.r, (byte) 21));
                }
                zv1Var.M5(true);
            }
        }
    }
}

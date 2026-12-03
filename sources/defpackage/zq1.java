package defpackage;
public final class zq1 implements Runnable {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final boolean d;
    public final q99 e;
    public final float f;
    public final float h;
    public final ea9 n;
    public final s87 r;
    public final bw1 s;

    public zq1(bw1 bw1Var, boolean z, boolean z2, int i, boolean z3, q99 q99Var, float f, float f2, ea9 ea9Var, s87 s87Var) {
        this.s = bw1Var;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = z3;
        this.e = q99Var;
        this.f = f;
        this.h = f2;
        this.n = ea9Var;
        this.r = s87Var;
    }

    @Override
    public final void run() {
        if (!this.a) {
            bw1 bw1Var = this.s;
            if (bw1Var.bd != null) {
                bw1Var.bd = null;
                if (this.b) {
                    bw1Var.z6(new yq1(this, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                } else {
                    bw1Var.z6(new kk1(this, this.r, (byte) 20));
                }
                bw1Var.M5(true);
            }
        }
    }
}

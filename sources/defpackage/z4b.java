package defpackage;
public final class z4b extends lj0 {
    public final int I;
    public final gx4 J;
    public long K;
    public boolean L;

    public z4b(kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, int i, Object obj, long j, long j2, long j3, int i2, gx4 gx4Var2) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = gx4Var2;
    }

    @Override
    public final void a() {
        aaa[] aaaVarArr;
        rkb rkbVar = this.r;
        la7 la7Var = this.y;
        la7Var.getClass();
        int i = 0;
        for (aaa aaaVar : (aaa[]) la7Var.c) {
            if (aaaVar.I != 0) {
                aaaVar.I = 0L;
                aaaVar.C = true;
            }
        }
        llc R = la7Var.R(this.I);
        R.g(this.J);
        try {
            long open = rkbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            vg3 vg3Var = new vg3(rkbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i != -1) {
                    this.K = j + i;
                    i = R.f(vg3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    w4f.a(rkbVar);
                    this.L = true;
                    return;
                }
            }
        } catch (Throwable th) {
            w4f.a(rkbVar);
            throw th;
        }
    }

    @Override
    public final boolean c() {
        return this.L;
    }

    @Override
    public final void i() {
    }
}

package defpackage;
public final class yua extends yh0 {
    public final int F;
    public final ur4 G;
    public long H;
    public boolean I;

    public yua(q93 q93Var, w93 w93Var, ur4 ur4Var, int i, Object obj, long j, long j2, long j3, int i2, ur4 ur4Var2) {
        super(q93Var, w93Var, ur4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = ur4Var2;
    }

    @Override
    public final void a() {
        v0a[] v0aVarArr;
        mab mabVar = this.r;
        jj2 jj2Var = this.y;
        jj2Var.getClass();
        int i = 0;
        for (v0a v0aVar : (v0a[]) jj2Var.c) {
            if (v0aVar.I != 0) {
                v0aVar.I = 0L;
                v0aVar.C = true;
            }
        }
        jac L = jj2Var.L(this.F);
        L.g(this.G);
        try {
            long open = mabVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            md3 md3Var = new md3(mabVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = L.f(md3Var, Integer.MAX_VALUE, true);
                } else {
                    L.a(this.h, 1, (int) j, 0, null);
                    pqe.a(mabVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            pqe.a(mabVar);
            throw th;
        }
    }

    @Override
    public final boolean d() {
        return this.I;
    }

    @Override
    public final void c() {
    }
}

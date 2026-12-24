package defpackage;
public final class y5b extends lj0 {
    public final int I;
    public final ix4 J;
    public long K;
    public boolean L;

    public y5b(mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, int i, Object obj, long j, long j2, long j3, int i2, ix4 ix4Var2) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.I = i2;
        this.J = ix4Var2;
    }

    @Override
    public final void a() {
        aba[] abaVarArr;
        qlb qlbVar = this.r;
        ab7 ab7Var = this.y;
        ab7Var.getClass();
        int i = 0;
        for (aba abaVar : (aba[]) ab7Var.c) {
            if (abaVar.I != 0) {
                abaVar.I = 0L;
                abaVar.C = true;
            }
        }
        vmc R = ab7Var.R(this.I);
        R.g(this.J);
        try {
            long open = qlbVar.open(this.b.b(this.K));
            if (open != -1) {
                open += this.K;
            }
            xg3 xg3Var = new xg3(qlbVar, this.K, open);
            while (true) {
                long j = this.K;
                if (i != -1) {
                    this.K = j + i;
                    i = R.f(xg3Var, Integer.MAX_VALUE, true);
                } else {
                    R.a(this.h, 1, (int) j, 0, null);
                    b6f.a(qlbVar);
                    this.L = true;
                    return;
                }
            }
        } catch (Throwable th) {
            b6f.a(qlbVar);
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

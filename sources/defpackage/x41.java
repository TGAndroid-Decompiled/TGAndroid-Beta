package defpackage;

import android.util.SparseArray;
public final class x41 implements db4 {
    public static final e31 s = new Object();
    public final bb4 a;
    public final int b;
    public final hs4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public vj2 f;
    public long h;
    public x7a n;
    public hs4[] r;

    public x41(bb4 bb4Var, int i, hs4 hs4Var) {
        this.a = bb4Var;
        this.b = i;
        this.c = hs4Var;
    }

    @Override
    public final void C() {
        SparseArray sparseArray = this.d;
        hs4[] hs4VarArr = new hs4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            hs4 hs4Var = ((v41) sparseArray.valueAt(i)).d;
            hs4Var.getClass();
            hs4VarArr[i] = hs4Var;
        }
        this.r = hs4VarArr;
    }

    public final ck2 a() {
        x7a x7aVar = this.n;
        if (x7aVar instanceof ck2) {
            return (ck2) x7aVar;
        }
        if (x7aVar instanceof ls6) {
            return ((ls6) x7aVar).a;
        }
        return null;
    }

    public final void b(vj2 vj2Var, long j, long j2) {
        this.f = vj2Var;
        this.h = j2;
        boolean z = this.e;
        bb4 bb4Var = this.a;
        if (!z) {
            bb4Var.f(this);
            if (j != -9223372036854775807L) {
                bb4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        bb4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                v41 v41Var = (v41) sparseArray.valueAt(i);
                if (vj2Var == null) {
                    v41Var.e = v41Var.c;
                } else {
                    v41Var.f = j2;
                    dcc P = vj2Var.P(v41Var.a);
                    v41Var.e = P;
                    hs4 hs4Var = v41Var.d;
                    if (hs4Var != null) {
                        P.g(hs4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final dcc m0(int i, int i2) {
        boolean z;
        hs4 hs4Var;
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            if (i2 == this.b) {
                hs4Var = this.c;
            } else {
                hs4Var = null;
            }
            v41Var = new v41(i, i2, hs4Var);
            vj2 vj2Var = this.f;
            long j = this.h;
            if (vj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                dcc P = vj2Var.P(i2);
                v41Var.e = P;
                hs4 hs4Var2 = v41Var.d;
                if (hs4Var2 != null) {
                    P.g(hs4Var2);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override
    public final void w0(x7a x7aVar) {
        this.n = x7aVar;
    }
}

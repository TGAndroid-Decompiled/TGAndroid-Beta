package defpackage;

import android.util.SparseArray;
public final class x41 implements oa4 {
    public static final e31 s = new Object();
    public final ma4 a;
    public final int b;
    public final ur4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public jj2 f;
    public long h;
    public w6a n;
    public ur4[] r;

    public x41(ma4 ma4Var, int i, ur4 ur4Var) {
        this.a = ma4Var;
        this.b = i;
        this.c = ur4Var;
    }

    @Override
    public final void A() {
        SparseArray sparseArray = this.d;
        ur4[] ur4VarArr = new ur4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ur4 ur4Var = ((v41) sparseArray.valueAt(i)).d;
            ur4Var.getClass();
            ur4VarArr[i] = ur4Var;
        }
        this.r = ur4VarArr;
    }

    public final qj2 a() {
        w6a w6aVar = this.n;
        if (w6aVar instanceof qj2) {
            return (qj2) w6aVar;
        }
        if (w6aVar instanceof qr6) {
            return ((qr6) w6aVar).a;
        }
        return null;
    }

    public final void b(jj2 jj2Var, long j, long j2) {
        this.f = jj2Var;
        this.h = j2;
        boolean z = this.e;
        ma4 ma4Var = this.a;
        if (!z) {
            ma4Var.f(this);
            if (j != -9223372036854775807L) {
                ma4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        ma4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                v41 v41Var = (v41) sparseArray.valueAt(i);
                if (jj2Var == null) {
                    v41Var.e = v41Var.c;
                } else {
                    v41Var.f = j2;
                    jac L = jj2Var.L(v41Var.a);
                    v41Var.e = L;
                    ur4 ur4Var = v41Var.d;
                    if (ur4Var != null) {
                        L.g(ur4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final jac m0(int i, int i2) {
        boolean z;
        ur4 ur4Var;
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            if (i2 == this.b) {
                ur4Var = this.c;
            } else {
                ur4Var = null;
            }
            v41Var = new v41(i, i2, ur4Var);
            jj2 jj2Var = this.f;
            long j = this.h;
            if (jj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                jac L = jj2Var.L(i2);
                v41Var.e = L;
                ur4 ur4Var2 = v41Var.d;
                if (ur4Var2 != null) {
                    L.g(ur4Var2);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override
    public final void x0(w6a w6aVar) {
        this.n = w6aVar;
    }
}

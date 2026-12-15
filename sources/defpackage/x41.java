package defpackage;

import android.util.SparseArray;
public final class x41 implements eb4 {
    public static final e31 s = new Object();
    public final cb4 a;
    public final int b;
    public final is4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public vj2 f;
    public long h;
    public a8a n;
    public is4[] r;

    public x41(cb4 cb4Var, int i, is4 is4Var) {
        this.a = cb4Var;
        this.b = i;
        this.c = is4Var;
    }

    @Override
    public final void C() {
        SparseArray sparseArray = this.d;
        is4[] is4VarArr = new is4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            is4 is4Var = ((v41) sparseArray.valueAt(i)).d;
            is4Var.getClass();
            is4VarArr[i] = is4Var;
        }
        this.r = is4VarArr;
    }

    public final ck2 a() {
        a8a a8aVar = this.n;
        if (a8aVar instanceof ck2) {
            return (ck2) a8aVar;
        }
        if (a8aVar instanceof os6) {
            return ((os6) a8aVar).a;
        }
        return null;
    }

    public final void b(vj2 vj2Var, long j, long j2) {
        this.f = vj2Var;
        this.h = j2;
        boolean z = this.e;
        cb4 cb4Var = this.a;
        if (!z) {
            cb4Var.f(this);
            if (j != -9223372036854775807L) {
                cb4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        cb4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                v41 v41Var = (v41) sparseArray.valueAt(i);
                if (vj2Var == null) {
                    v41Var.e = v41Var.c;
                } else {
                    v41Var.f = j2;
                    hcc P = vj2Var.P(v41Var.a);
                    v41Var.e = P;
                    is4 is4Var = v41Var.d;
                    if (is4Var != null) {
                        P.g(is4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final hcc m0(int i, int i2) {
        boolean z;
        is4 is4Var;
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
            if (i2 == this.b) {
                is4Var = this.c;
            } else {
                is4Var = null;
            }
            v41Var = new v41(i, i2, is4Var);
            vj2 vj2Var = this.f;
            long j = this.h;
            if (vj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                hcc P = vj2Var.P(i2);
                v41Var.e = P;
                is4 is4Var2 = v41Var.d;
                if (is4Var2 != null) {
                    P.g(is4Var2);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override
    public final void w0(a8a a8aVar) {
        this.n = a8aVar;
    }
}

package defpackage;

import android.util.SparseArray;
public final class x41 implements na4 {
    public static final e31 s = new Object();
    public final la4 a;
    public final int b;
    public final sr4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public jj2 f;
    public long h;
    public q6a n;
    public sr4[] r;

    public x41(la4 la4Var, int i, sr4 sr4Var) {
        this.a = la4Var;
        this.b = i;
        this.c = sr4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        sr4[] sr4VarArr = new sr4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            sr4 sr4Var = ((v41) sparseArray.valueAt(i)).d;
            sr4Var.getClass();
            sr4VarArr[i] = sr4Var;
        }
        this.r = sr4VarArr;
    }

    @Override
    public final void Q0(q6a q6aVar) {
        this.n = q6aVar;
    }

    public final qj2 a() {
        q6a q6aVar = this.n;
        if (q6aVar instanceof qj2) {
            return (qj2) q6aVar;
        }
        if (q6aVar instanceof pr6) {
            return ((pr6) q6aVar).a;
        }
        return null;
    }

    public final void b(jj2 jj2Var, long j, long j2) {
        this.f = jj2Var;
        this.h = j2;
        boolean z = this.e;
        la4 la4Var = this.a;
        if (!z) {
            la4Var.f(this);
            if (j != -9223372036854775807L) {
                la4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        la4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                v41 v41Var = (v41) sparseArray.valueAt(i);
                if (jj2Var == null) {
                    v41Var.e = v41Var.c;
                } else {
                    v41Var.f = j2;
                    dac Q = jj2Var.Q(v41Var.a);
                    v41Var.e = Q;
                    sr4 sr4Var = v41Var.d;
                    if (sr4Var != null) {
                        Q.g(sr4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final dac o0(int i, int i2) {
        boolean z;
        sr4 sr4Var;
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            if (i2 == this.b) {
                sr4Var = this.c;
            } else {
                sr4Var = null;
            }
            v41Var = new v41(i, i2, sr4Var);
            jj2 jj2Var = this.f;
            long j = this.h;
            if (jj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                dac Q = jj2Var.Q(i2);
                v41Var.e = Q;
                sr4 sr4Var2 = v41Var.d;
                if (sr4Var2 != null) {
                    Q.g(sr4Var2);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }
}

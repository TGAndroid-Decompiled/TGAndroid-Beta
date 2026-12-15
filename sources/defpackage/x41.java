package defpackage;

import android.util.SparseArray;
public final class x41 implements bb4 {
    public static final e31 s = new Object();
    public final za4 a;
    public final int b;
    public final fs4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public vj2 f;
    public long h;
    public u7a n;
    public fs4[] r;

    public x41(za4 za4Var, int i, fs4 fs4Var) {
        this.a = za4Var;
        this.b = i;
        this.c = fs4Var;
    }

    @Override
    public final void C() {
        SparseArray sparseArray = this.d;
        fs4[] fs4VarArr = new fs4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            fs4 fs4Var = ((v41) sparseArray.valueAt(i)).d;
            fs4Var.getClass();
            fs4VarArr[i] = fs4Var;
        }
        this.r = fs4VarArr;
    }

    public final ck2 a() {
        u7a u7aVar = this.n;
        if (u7aVar instanceof ck2) {
            return (ck2) u7aVar;
        }
        if (u7aVar instanceof js6) {
            return ((js6) u7aVar).a;
        }
        return null;
    }

    public final void b(vj2 vj2Var, long j, long j2) {
        this.f = vj2Var;
        this.h = j2;
        boolean z = this.e;
        za4 za4Var = this.a;
        if (!z) {
            za4Var.f(this);
            if (j != -9223372036854775807L) {
                za4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        za4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                v41 v41Var = (v41) sparseArray.valueAt(i);
                if (vj2Var == null) {
                    v41Var.e = v41Var.c;
                } else {
                    v41Var.f = j2;
                    wbc P = vj2Var.P(v41Var.a);
                    v41Var.e = P;
                    fs4 fs4Var = v41Var.d;
                    if (fs4Var != null) {
                        P.g(fs4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final wbc m0(int i, int i2) {
        boolean z;
        fs4 fs4Var;
        SparseArray sparseArray = this.d;
        v41 v41Var = (v41) sparseArray.get(i);
        if (v41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            a7f.p(z);
            if (i2 == this.b) {
                fs4Var = this.c;
            } else {
                fs4Var = null;
            }
            v41Var = new v41(i, i2, fs4Var);
            vj2 vj2Var = this.f;
            long j = this.h;
            if (vj2Var == null) {
                v41Var.e = v41Var.c;
            } else {
                v41Var.f = j;
                wbc P = vj2Var.P(i2);
                v41Var.e = P;
                fs4 fs4Var2 = v41Var.d;
                if (fs4Var2 != null) {
                    P.g(fs4Var2);
                }
            }
            sparseArray.put(i, v41Var);
        }
        return v41Var;
    }

    @Override
    public final void w0(u7a u7aVar) {
        this.n = u7aVar;
    }
}

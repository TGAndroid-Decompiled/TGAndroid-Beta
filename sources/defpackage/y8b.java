package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class y8b extends mre {
    public int a;
    public final q8b b;
    public final l96 c;
    public final SparseIntArray d = new SparseIntArray();
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;

    public y8b(q8b q8bVar, l96 l96Var) {
        this.b = q8bVar;
        this.c = l96Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        if (this.d.get(i) == this.b.d(i2)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        q8b q8bVar = this.b;
        if (i3 == 13 && q8bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && q8bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - q8bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == q8bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == q8bVar.h) {
                return true;
            }
            if (i == this.g && i2 == q8bVar.r) {
                return true;
            }
            if (i == this.h && i2 == q8bVar.s) {
                return true;
            }
            if (i == this.i && i2 == q8bVar.w) {
                return true;
            }
            if (i == this.j && i2 == q8bVar.x) {
                return true;
            }
            if (i == this.k && i2 == q8bVar.y) {
                return true;
            }
            if (i == this.l && i2 == q8bVar.n) {
                return true;
            }
            if (i == this.m && i2 == q8bVar.E) {
                return true;
            }
            if (i == this.q && i2 == q8bVar.L) {
                return true;
            }
            if (i == this.r && i2 == q8bVar.M) {
                return true;
            }
            if (i == this.s && i2 == q8bVar.N) {
                return true;
            }
            if (i == this.t && i2 == q8bVar.O) {
                return true;
            }
            if (i == this.u && i2 == q8bVar.P) {
                return true;
            }
            if (i == this.v && i2 == q8bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == q8bVar.F) {
                return true;
            }
            if (i == this.o && i2 == q8bVar.G) {
                return true;
            }
            if (i == this.p && i2 == q8bVar.H) {
                return true;
            }
            return false;
        }
    }

    @Override
    public final int c() {
        return this.b.d0;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        q8b q8bVar = this.b;
        this.a = q8bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, q8bVar.d(i3));
        }
        this.e = q8bVar.e;
        this.f = q8bVar.h;
        this.g = q8bVar.r;
        this.h = q8bVar.s;
        this.i = q8bVar.w;
        this.j = q8bVar.x;
        this.k = q8bVar.y;
        this.l = q8bVar.n;
        this.m = q8bVar.E;
        this.w = q8bVar.J;
        this.x = q8bVar.K;
        this.n = q8bVar.F;
        this.o = q8bVar.G;
        this.p = q8bVar.H;
        this.q = q8bVar.L;
        this.r = q8bVar.M;
        this.s = q8bVar.N;
        this.t = q8bVar.O;
        this.u = q8bVar.P;
        this.v = q8bVar.Q;
        q8bVar.E();
        l96 l96Var = this.c;
        int K0 = l96Var.K0();
        int M0 = l96Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (q8bVar.c(K0) != -1 && (m = l96Var.m(K0)) != null) {
                    j = q8bVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            } else {
                i = 0;
                j = -1;
                break;
            }
        }
        p48.a(this, true).c(q8bVar);
        if (j != -1) {
            while (true) {
                if (i2 < q8bVar.d0) {
                    if (q8bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                l96Var.g1(i2, i);
            }
        }
    }
}

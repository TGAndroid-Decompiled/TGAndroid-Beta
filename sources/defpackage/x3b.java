package defpackage;

import android.util.SparseIntArray;
import android.view.View;
public final class x3b extends nle {
    public int a;
    public final p3b b;
    public final a66 c;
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

    public x3b(p3b p3bVar, a66 a66Var) {
        this.b = p3bVar;
        this.c = a66Var;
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
        p3b p3bVar = this.b;
        if (i3 == 13 && p3bVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && p3bVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            if (i - i4 == i2 - p3bVar.J) {
                return true;
            }
            return false;
        } else if (i == this.e && i2 == p3bVar.e) {
            return true;
        } else {
            if (i == this.f && i2 == p3bVar.h) {
                return true;
            }
            if (i == this.g && i2 == p3bVar.r) {
                return true;
            }
            if (i == this.h && i2 == p3bVar.s) {
                return true;
            }
            if (i == this.i && i2 == p3bVar.w) {
                return true;
            }
            if (i == this.j && i2 == p3bVar.x) {
                return true;
            }
            if (i == this.k && i2 == p3bVar.y) {
                return true;
            }
            if (i == this.l && i2 == p3bVar.n) {
                return true;
            }
            if (i == this.m && i2 == p3bVar.E) {
                return true;
            }
            if (i == this.q && i2 == p3bVar.L) {
                return true;
            }
            if (i == this.r && i2 == p3bVar.M) {
                return true;
            }
            if (i == this.s && i2 == p3bVar.N) {
                return true;
            }
            if (i == this.t && i2 == p3bVar.O) {
                return true;
            }
            if (i == this.u && i2 == p3bVar.P) {
                return true;
            }
            if (i == this.v && i2 == p3bVar.Q) {
                return true;
            }
            if (i == this.n && i2 == p3bVar.F) {
                return true;
            }
            if (i == this.o && i2 == p3bVar.G) {
                return true;
            }
            if (i == this.p && i2 == p3bVar.H) {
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
        p3b p3bVar = this.b;
        this.a = p3bVar.d0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, p3bVar.d(i3));
        }
        this.e = p3bVar.e;
        this.f = p3bVar.h;
        this.g = p3bVar.r;
        this.h = p3bVar.s;
        this.i = p3bVar.w;
        this.j = p3bVar.x;
        this.k = p3bVar.y;
        this.l = p3bVar.n;
        this.m = p3bVar.E;
        this.w = p3bVar.J;
        this.x = p3bVar.K;
        this.n = p3bVar.F;
        this.o = p3bVar.G;
        this.p = p3bVar.H;
        this.q = p3bVar.L;
        this.r = p3bVar.M;
        this.s = p3bVar.N;
        this.t = p3bVar.O;
        this.u = p3bVar.P;
        this.v = p3bVar.Q;
        p3bVar.E();
        a66 a66Var = this.c;
        int K0 = a66Var.K0();
        int M0 = a66Var.M0();
        while (true) {
            if (K0 <= M0) {
                if (p3bVar.c(K0) != -1 && (m = a66Var.m(K0)) != null) {
                    j = p3bVar.c(K0);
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
        zz7.a(this, true).c(p3bVar);
        if (j != -1) {
            while (true) {
                if (i2 < p3bVar.d0) {
                    if (p3bVar.c(i2) == j) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            if (i2 > 0) {
                a66Var.g1(i2, i);
            }
        }
    }
}

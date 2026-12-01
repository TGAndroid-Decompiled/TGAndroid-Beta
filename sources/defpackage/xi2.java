package defpackage;
public final class xi2 implements ux9 {
    public final yi2 a;
    public final sx9 b;
    public final int c;
    public boolean d;
    public final yi2 e;

    public xi2(yi2 yi2Var, yi2 yi2Var2, sx9 sx9Var, int i) {
        this.e = yi2Var;
        this.a = yi2Var2;
        this.b = sx9Var;
        this.c = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        if (!this.d) {
            yi2 yi2Var = this.e;
            jp jpVar = yi2Var.h;
            int[] iArr = yi2Var.b;
            int i = this.c;
            jpVar.i(iArr[i], yi2Var.c[i], 0, null, yi2Var.K);
            this.d = true;
        }
    }

    @Override
    public final boolean i() {
        yi2 yi2Var = this.e;
        if (!yi2Var.y() && this.b.A(yi2Var.S)) {
            return true;
        }
        return false;
    }

    @Override
    public final int m(long j) {
        yi2 yi2Var = this.e;
        if (yi2Var.y()) {
            return 0;
        }
        boolean z = yi2Var.S;
        sx9 sx9Var = this.b;
        int x = sx9Var.x(j, z);
        ah0 ah0Var = yi2Var.M;
        if (ah0Var != null) {
            x = Math.min(x, ah0Var.d(this.c + 1) - sx9Var.v());
        }
        sx9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        yi2 yi2Var = this.e;
        if (!yi2Var.y()) {
            ah0 ah0Var = yi2Var.M;
            sx9 sx9Var = this.b;
            if (ah0Var != null && ah0Var.d(this.c + 1) <= sx9Var.v()) {
                return -3;
            }
            b();
            return sx9Var.F(jl4Var, ya3Var, i, yi2Var.S);
        }
        return -3;
    }

    @Override
    public final void g() {
    }
}

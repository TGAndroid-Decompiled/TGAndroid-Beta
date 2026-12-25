package defpackage;
public final class yn2 implements caa {
    public final caa a;
    public final boolean b;
    public boolean c;
    public final zn2 d;

    public yn2(zn2 zn2Var, caa caaVar, boolean z) {
        this.d = zn2Var;
        this.a = caaVar;
        this.b = z;
    }

    @Override
    public final int a() {
        int a = this.a.a();
        if (this.d.s != Long.MIN_VALUE) {
            a |= 1;
        }
        if (this.b) {
            return (a & (-3)) | 4;
        }
        return a;
    }

    @Override
    public final void g() {
        this.a.g();
    }

    @Override
    public final boolean j() {
        if (!this.d.a() && this.a.j()) {
            return true;
        }
        return false;
    }

    @Override
    public final int o(long j) {
        if (this.d.a()) {
            return -3;
        }
        return this.a.o(j);
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        zn2 zn2Var = this.d;
        if (zn2Var.a()) {
            return -3;
        }
        boolean z = zn2Var.x;
        caa caaVar = this.a;
        if (z) {
            int r = caaVar.r(yi4Var, ze3Var, i);
            if (r == -5) {
                zn2.g(yi4Var, zn2Var.r, zn2Var.s);
                return -5;
            }
            return r;
        } else if (this.c) {
            ze3Var.setFlags(4);
            return -4;
        } else {
            long v = zn2Var.v();
            int r2 = caaVar.r(yi4Var, ze3Var, i);
            if (zn2Var.n != -9223372036854775807L && r2 != -3) {
                zn2Var.n = -9223372036854775807L;
            }
            if (r2 == -5) {
                zn2.g(yi4Var, zn2Var.r, zn2Var.s);
                return -5;
            }
            long j = zn2Var.s;
            if (j != Long.MIN_VALUE && ((r2 == -4 && ze3Var.e >= j) || (r2 == -3 && v == Long.MIN_VALUE && !ze3Var.d))) {
                ze3Var.clear();
                ze3Var.setFlags(4);
                this.c = true;
                return -4;
            }
            return r2;
        }
    }
}

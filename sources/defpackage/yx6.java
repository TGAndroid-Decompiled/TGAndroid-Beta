package defpackage;
public final class yx6 implements x57, w57 {
    public final sb7 a;
    public final long b;
    public final re3 c;
    public ni0 d;
    public x57 e;
    public w57 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public yx6(sb7 sb7Var, re3 re3Var, long j) {
        this.a = sb7Var;
        this.c = re3Var;
        this.b = j;
    }

    @Override
    public final void V(ipa ipaVar) {
        x57 x57Var = (x57) ipaVar;
        w57 w57Var = this.f;
        String str = ovc.a;
        w57Var.V(this);
    }

    public final void a(sb7 sb7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ni0 ni0Var = this.d;
        ni0Var.getClass();
        x57 c = ni0Var.c(sb7Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.h();
        }
        if (this.f != null) {
            this.e.s(this, j);
        }
    }

    @Override
    public final long c(long j) {
        x57 x57Var = this.e;
        if (x57Var != null) {
            return x57Var.c(j);
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final long e(id4[] id4VarArr, boolean[] zArr, o9a[] o9aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.e(id4VarArr, zArr, o9aVarArr, zArr2, j);
    }

    @Override
    public final boolean f() {
        x57 x57Var = this.e;
        if (x57Var != null && x57Var.f()) {
            return true;
        }
        return false;
    }

    @Override
    public final void h() {
        this.n = true;
        x57 x57Var = this.e;
        if (x57Var != null) {
            x57Var.h();
        }
    }

    @Override
    public final long i() {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.i();
    }

    @Override
    public final long j(long j, tfa tfaVar) {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.j(j, tfaVar);
    }

    @Override
    public final void l() {
        x57 x57Var = this.e;
        if (x57Var != null) {
            x57Var.l();
            return;
        }
        ni0 ni0Var = this.d;
        if (ni0Var != null) {
            ni0Var.k();
        }
    }

    @Override
    public final long m(long j) {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.m(j);
    }

    @Override
    public final void n(long j) {
        x57 x57Var = this.e;
        String str = ovc.a;
        x57Var.n(j);
    }

    @Override
    public final long q() {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.q();
    }

    @Override
    public final void r(x57 x57Var) {
        w57 w57Var = this.f;
        String str = ovc.a;
        w57Var.r(this);
    }

    @Override
    public final void s(w57 w57Var, long j) {
        this.f = w57Var;
        x57 x57Var = this.e;
        if (x57Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            x57Var.s(this, j2);
        }
    }

    @Override
    public final okc t() {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.t();
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        x57 x57Var = this.e;
        if (x57Var != null && x57Var.u(wm6Var)) {
            return true;
        }
        return false;
    }

    @Override
    public final long v() {
        x57 x57Var = this.e;
        String str = ovc.a;
        return x57Var.v();
    }

    @Override
    public final void w(long j) {
        x57 x57Var = this.e;
        String str = ovc.a;
        x57Var.w(j);
    }
}

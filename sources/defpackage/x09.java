package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class x09 extends ch0 {
    public final l83 i;
    public final s38 j;
    public final ws3 k;
    public final rcf l;
    public final int m;
    public final jq4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public a8c t;
    public iw6 u;

    public x09(iw6 iw6Var, l83 l83Var, s38 s38Var, ws3 ws3Var, rcf rcfVar, int i, jq4 jq4Var) {
        this.u = iw6Var;
        this.i = l83Var;
        this.j = s38Var;
        this.k = ws3Var;
        this.l = rcfVar;
        this.m = i;
        this.n = jq4Var;
    }

    @Override
    public final boolean a(iw6 iw6Var) {
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        dw6 dw6Var2 = iw6Var.b;
        if (dw6Var2 != null && dw6Var2.a.equals(dw6Var.a) && dw6Var2.h == dw6Var.h && Objects.equals(dw6Var2.f, dw6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        n83 createDataSource = this.i.createDataSource();
        a8c a8cVar = this.t;
        if (a8cVar != null) {
            createDataSource.addTransferListener(a8cVar);
        }
        dw6 dw6Var = i().b;
        dw6Var.getClass();
        Uri uri = dw6Var.a;
        this.g.getClass();
        return new v09(uri, createDataSource, new u07((n94) this.j.b, (byte) 11), this.k, new ts3(this.d.c, 0, y27Var), this.l, b(y27Var), this, u07Var, dw6Var.f, this.m, this.n, mhc.T(dw6Var.h), null);
    }

    @Override
    public final synchronized iw6 i() {
        return this.u;
    }

    @Override
    public final void m(a8c a8cVar) {
        this.t = a8cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        yk8 yk8Var = this.g;
        yk8Var.getClass();
        ws3 ws3Var = this.k;
        ws3Var.w(myLooper, yk8Var);
        ws3Var.a();
        u();
    }

    @Override
    public final void o(bx6 bx6Var) {
        sx9[] sx9VarArr;
        v09 v09Var = (v09) bx6Var;
        if (v09Var.P) {
            for (sx9 sx9Var : v09Var.M) {
                sx9Var.l();
                qs3 qs3Var = sx9Var.h;
                if (qs3Var != null) {
                    qs3Var.c(sx9Var.e);
                    sx9Var.h = null;
                    sx9Var.g = null;
                }
            }
        }
        v09Var.y.g0(v09Var);
        v09Var.I.removeCallbacksAndMessages(null);
        v09Var.J = null;
        v09Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(iw6 iw6Var) {
        this.u = iw6Var;
    }

    public final void u() {
        cw6 cw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        iw6 i = i();
        if (z2) {
            cw6Var = i.c;
        } else {
            cw6Var = null;
        }
        exb graVar = new gra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, cw6Var);
        if (this.o) {
            graVar = new il6(graVar, (byte) 1);
        }
        n(graVar);
    }

    public final void v(long j, u3a u3aVar, boolean z) {
        if (!this.s || !u3aVar.d()) {
            this.s = !u3aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = u3aVar.c();
            if (!this.o && this.p == j && this.q == c && this.r == z) {
                return;
            }
            this.p = j;
            this.q = c;
            this.r = z;
            this.o = false;
            u();
        }
    }
}

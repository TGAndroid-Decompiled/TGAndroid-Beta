package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class w09 extends ch0 {
    public final l83 i;
    public final d38 j;
    public final xs3 k;
    public final qcf l;
    public final int m;
    public final kq4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public y7c t;
    public jw6 u;

    public w09(jw6 jw6Var, l83 l83Var, d38 d38Var, xs3 xs3Var, qcf qcfVar, int i, kq4 kq4Var) {
        this.u = jw6Var;
        this.i = l83Var;
        this.j = d38Var;
        this.k = xs3Var;
        this.l = qcfVar;
        this.m = i;
        this.n = kq4Var;
    }

    @Override
    public final boolean a(jw6 jw6Var) {
        ew6 ew6Var = i().b;
        ew6Var.getClass();
        ew6 ew6Var2 = jw6Var.b;
        if (ew6Var2 != null && ew6Var2.a.equals(ew6Var.a) && ew6Var2.h == ew6Var.h && Objects.equals(ew6Var2.f, ew6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        n83 createDataSource = this.i.createDataSource();
        y7c y7cVar = this.t;
        if (y7cVar != null) {
            createDataSource.addTransferListener(y7cVar);
        }
        ew6 ew6Var = i().b;
        ew6Var.getClass();
        Uri uri = ew6Var.a;
        this.g.getClass();
        return new u09(uri, createDataSource, new v07((o94) this.j.b, (byte) 11), this.k, new us3(this.d.c, 0, z27Var), this.l, b(z27Var), this, v07Var, ew6Var.f, this.m, this.n, jhc.T(ew6Var.h), null);
    }

    @Override
    public final synchronized jw6 i() {
        return this.u;
    }

    @Override
    public final void m(y7c y7cVar) {
        this.t = y7cVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        wk8 wk8Var = this.g;
        wk8Var.getClass();
        xs3 xs3Var = this.k;
        xs3Var.w(myLooper, wk8Var);
        xs3Var.a();
        u();
    }

    @Override
    public final void o(cx6 cx6Var) {
        rx9[] rx9VarArr;
        u09 u09Var = (u09) cx6Var;
        if (u09Var.P) {
            for (rx9 rx9Var : u09Var.M) {
                rx9Var.l();
                rs3 rs3Var = rx9Var.h;
                if (rs3Var != null) {
                    rs3Var.c(rx9Var.e);
                    rx9Var.h = null;
                    rx9Var.g = null;
                }
            }
        }
        u09Var.y.g0(u09Var);
        u09Var.I.removeCallbacksAndMessages(null);
        u09Var.J = null;
        u09Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(jw6 jw6Var) {
        this.u = jw6Var;
    }

    public final void u() {
        dw6 dw6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        jw6 i = i();
        if (z2) {
            dw6Var = i.c;
        } else {
            dw6Var = null;
        }
        cxb fraVar = new fra(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, dw6Var);
        if (this.o) {
            fraVar = new jl6(fraVar, (byte) 1);
        }
        n(fraVar);
    }

    public final void v(long j, t3a t3aVar, boolean z) {
        if (!this.s || !t3aVar.d()) {
            this.s = !t3aVar.d();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = t3aVar.c();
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

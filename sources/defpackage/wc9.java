package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class wc9 extends nj0 {
    public final ic3 i;
    public final dc8 j;
    public final jy3 k;
    public final jxe l;
    public final int m;
    public final gx4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public kmc t;
    public d67 u;

    public wc9(d67 d67Var, ic3 ic3Var, dc8 dc8Var, jy3 jy3Var, jxe jxeVar, int i, gx4 gx4Var) {
        this.u = d67Var;
        this.i = ic3Var;
        this.j = dc8Var;
        this.k = jy3Var;
        this.l = jxeVar;
        this.m = i;
        this.n = gx4Var;
    }

    @Override
    public final boolean a(d67 d67Var) {
        y57 y57Var = i().b;
        y57Var.getClass();
        y57 y57Var2 = d67Var.b;
        if (y57Var2 != null && y57Var2.a.equals(y57Var.a) && y57Var2.h == y57Var.h && Objects.equals(y57Var2.f, y57Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        kc3 createDataSource = this.i.createDataSource();
        kmc kmcVar = this.t;
        if (kmcVar != null) {
            createDataSource.addTransferListener(kmcVar);
        }
        y57 y57Var = i().b;
        y57Var.getClass();
        Uri uri = y57Var.a;
        this.g.getClass();
        return new uc9(uri, createDataSource, new ma7((uf4) this.j.b, (byte) 11), this.k, new gy3(this.d.c, 0, qc7Var), this.l, b(qc7Var), this, z63Var, y57Var.f, this.m, this.n, swc.X(y57Var.h), null);
    }

    @Override
    public final synchronized d67 i() {
        return this.u;
    }

    @Override
    public final void m(kmc kmcVar) {
        this.t = kmcVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jw8 jw8Var = this.g;
        jw8Var.getClass();
        jy3 jy3Var = this.k;
        jy3Var.g0(myLooper, jw8Var);
        jy3Var.d();
        u();
    }

    @Override
    public final void o(u67 u67Var) {
        aaa[] aaaVarArr;
        uc9 uc9Var = (uc9) u67Var;
        if (uc9Var.S) {
            for (aaa aaaVar : uc9Var.P) {
                aaaVar.l();
                dy3 dy3Var = aaaVar.h;
                if (dy3Var != null) {
                    dy3Var.c(aaaVar.e);
                    aaaVar.h = null;
                    aaaVar.g = null;
                }
            }
        }
        uc9Var.y.l0(uc9Var);
        uc9Var.L.removeCallbacksAndMessages(null);
        uc9Var.M = null;
        uc9Var.n0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(d67 d67Var) {
        this.u = d67Var;
    }

    public final void u() {
        x57 x57Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        d67 i = i();
        if (z2) {
            x57Var = i.c;
        } else {
            x57Var = null;
        }
        lbc t4bVar = new t4b(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, x57Var);
        if (this.o) {
            t4bVar = new mv6(t4bVar, (byte) 1);
        }
        n(t4bVar);
    }

    public final void v(long j, iga igaVar, boolean z) {
        if (!this.s || !igaVar.e()) {
            this.s = !igaVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = igaVar.c();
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

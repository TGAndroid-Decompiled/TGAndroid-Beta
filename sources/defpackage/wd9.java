package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class wd9 extends nj0 {
    public final kc3 i;
    public final xc8 j;
    public final ly3 k;
    public final sye l;
    public final int m;
    public final ix4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public snc t;
    public s67 u;

    public wd9(s67 s67Var, kc3 kc3Var, xc8 xc8Var, ly3 ly3Var, sye syeVar, int i, ix4 ix4Var) {
        this.u = s67Var;
        this.i = kc3Var;
        this.j = xc8Var;
        this.k = ly3Var;
        this.l = syeVar;
        this.m = i;
        this.n = ix4Var;
    }

    @Override
    public final boolean a(s67 s67Var) {
        n67 n67Var = i().b;
        n67Var.getClass();
        n67 n67Var2 = s67Var.b;
        if (n67Var2 != null && n67Var2.a.equals(n67Var.a) && n67Var2.h == n67Var.h && Objects.equals(n67Var2.f, n67Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        mc3 createDataSource = this.i.createDataSource();
        snc sncVar = this.t;
        if (sncVar != null) {
            createDataSource.addTransferListener(sncVar);
        }
        n67 n67Var = i().b;
        n67Var.getClass();
        Uri uri = n67Var.a;
        this.g.getClass();
        return new ud9(uri, createDataSource, new bb7((wf4) this.j.b, (byte) 11), this.k, new iy3(this.d.c, 0, fd7Var), this.l, b(fd7Var), this, b73Var, n67Var.f, this.m, this.n, ayc.X(n67Var.h), null);
    }

    @Override
    public final synchronized s67 i() {
        return this.u;
    }

    @Override
    public final void m(snc sncVar) {
        this.t = sncVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        jx8 jx8Var = this.g;
        jx8Var.getClass();
        ly3 ly3Var = this.k;
        ly3Var.h0(myLooper, jx8Var);
        ly3Var.d();
        u();
    }

    @Override
    public final void o(j77 j77Var) {
        aba[] abaVarArr;
        ud9 ud9Var = (ud9) j77Var;
        if (ud9Var.S) {
            for (aba abaVar : ud9Var.P) {
                abaVar.l();
                fy3 fy3Var = abaVar.h;
                if (fy3Var != null) {
                    fy3Var.c(abaVar.e);
                    abaVar.h = null;
                    abaVar.g = null;
                }
            }
        }
        ud9Var.y.l0(ud9Var);
        ud9Var.L.removeCallbacksAndMessages(null);
        ud9Var.M = null;
        ud9Var.n0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(s67 s67Var) {
        this.u = s67Var;
    }

    public final void u() {
        m67 m67Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        s67 i = i();
        if (z2) {
            m67Var = i.c;
        } else {
            m67Var = null;
        }
        wcc s5bVar = new s5b(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, m67Var);
        if (this.o) {
            s5bVar = new pv6(s5bVar, (byte) 1);
        }
        n(s5bVar);
    }

    public final void v(long j, iha ihaVar, boolean z) {
        if (!this.s || !ihaVar.e()) {
            this.s = !ihaVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean c = ihaVar.c();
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

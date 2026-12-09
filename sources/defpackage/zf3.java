package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class zf3 implements yoc {
    public final nnc a;
    public final onc b;
    public final tnc c;
    public final ArrayDeque d;
    public final hn4 e;
    public Surface f;
    public ur4 g;
    public long h;
    public woc i;
    public Executor j;
    public lnc k;

    public zf3(nnc nncVar, onc oncVar, ipb ipbVar) {
        this.a = nncVar;
        this.b = oncVar;
        nncVar.k = ipbVar;
        hn4 hn4Var = new hn4(new nv2(nncVar, (byte) 21));
        this.e = hn4Var;
        this.c = new tnc(new jj2(this), nncVar, oncVar, hn4Var);
        this.d = new ArrayDeque();
        this.g = new ur4(new tr4());
        this.h = -9223372036854775807L;
        this.i = woc.C;
        this.j = new tc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        tnc tncVar = this.c;
        long j = tncVar.k;
        if (j != -9223372036854775807L && tncVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void c(Surface surface, dva dvaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void d(float f) {
        this.a.g(f);
    }

    @Override
    public final void e() {
        this.b.b();
        nnc nncVar = this.a;
        nncVar.d = false;
        nncVar.h = -9223372036854775807L;
        snc sncVar = nncVar.b;
        sncVar.d = false;
        pnc pncVar = sncVar.c;
        if (pncVar != null) {
            pncVar.b();
        }
        sncVar.a();
    }

    @Override
    public final void f(tm4 tm4Var) {
        this.i = tm4Var;
        this.j = wq3.a;
    }

    @Override
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void h(ur4 ur4Var, long j, int i, List list) {
        long j2;
        long j3;
        p5f.p(list.isEmpty());
        int i2 = ur4Var.A;
        int i3 = ur4Var.B;
        ur4 ur4Var2 = this.g;
        int i4 = ur4Var2.A;
        tnc tncVar = this.c;
        if (i2 != i4 || i3 != ur4Var2.B) {
            hr hrVar = tncVar.d;
            long j4 = tncVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            hrVar.b(j2, new zoc(i2, i3));
        }
        float f = ur4Var.F;
        if (f != this.g.F) {
            hn4 hn4Var = this.e;
            hn4Var.f = f;
            hn4Var.a.c();
            hn4Var.b.c();
            hn4Var.c = false;
            hn4Var.d = -9223372036854775807L;
            hn4Var.e = 0;
            hn4Var.c();
        }
        this.g = ur4Var;
        if (j != this.h) {
            if (tncVar.f.c == 0) {
                tncVar.b.e(i);
                tncVar.m = j;
            } else {
                hr hrVar2 = tncVar.e;
                long j5 = tncVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                hrVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void j() {
        tnc tncVar = this.c;
        long j = tncVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            tncVar.i = Long.MIN_VALUE;
            tncVar.j = Long.MIN_VALUE;
        }
        tncVar.k = j;
    }

    @Override
    public final void k(int i) {
        snc sncVar = this.a.b;
        if (sncVar.i == i) {
            return;
        }
        sncVar.i = i;
        sncVar.c(true);
    }

    @Override
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean m(long j, us6 us6Var) {
        this.d.add(us6Var);
        tnc tncVar = this.c;
        vw4 vw4Var = tncVar.f;
        int i = vw4Var.c;
        long[] jArr = (long[]) vw4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = vw4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) vw4Var.e, 0, r5, i3, i2);
                vw4Var.a = 0;
                int i4 = vw4Var.c;
                vw4Var.b = i4 - 1;
                vw4Var.e = r5;
                vw4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                bqb.b();
                return false;
            }
        }
        int i5 = (vw4Var.b + 1) & vw4Var.d;
        vw4Var.b = i5;
        jArr[i5] = j;
        vw4Var.c = i + 1;
        tncVar.i = j;
        tncVar.k = -9223372036854775807L;
        this.j.execute(new ed3(this, (byte) 3));
        return true;
    }

    @Override
    public final boolean n(ur4 ur4Var) {
        return true;
    }

    @Override
    public final void o(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            nnc nncVar = this.a;
            nncVar.b.b();
            nncVar.f = -9223372036854775807L;
            nncVar.e = Math.min(nncVar.e, 1);
            nncVar.h = -9223372036854775807L;
            nncVar.m = false;
        }
        this.b.b();
        tnc tncVar = this.c;
        hr hrVar = tncVar.d;
        vw4 vw4Var = tncVar.f;
        vw4Var.a = 0;
        vw4Var.b = -1;
        vw4Var.c = 0;
        tncVar.i = -9223372036854775807L;
        tncVar.j = -9223372036854775807L;
        tncVar.k = -9223372036854775807L;
        hr hrVar2 = tncVar.e;
        if (hrVar2.s() > 0) {
            if (hrVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            p5f.f(z2);
            while (hrVar2.s() > 1) {
                hrVar2.l();
            }
            Object l = hrVar2.l();
            l.getClass();
            tncVar.m = ((Long) l).longValue();
        }
        if (hrVar.s() > 0) {
            if (hrVar.s() > 0) {
                z3 = true;
            }
            p5f.f(z3);
            while (hrVar.s() > 1) {
                hrVar.l();
            }
            Object l2 = hrVar.l();
            l2.getClass();
            hrVar.b(0L, (zoc) l2);
        }
        this.d.clear();
    }

    @Override
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (n84 e) {
            throw new xoc(e, this.g);
        }
    }

    @Override
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void t(lnc lncVar) {
        this.k = lncVar;
    }

    @Override
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        nnc nncVar = this.a;
        if (nncVar.e == 0) {
            nncVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}

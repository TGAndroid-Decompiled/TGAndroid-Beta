package defpackage;

import android.content.Context;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
public final class vv8 implements z1d {
    public final int a;
    public x06 b;
    public gx4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public w1d h;
    public Executor i;
    public boolean j;
    public final yv8 k;

    public vv8(yv8 yv8Var, Context context) {
        int i;
        this.k = yv8Var;
        if (swc.Q(context)) {
            i = 1;
        } else {
            i = 5;
        }
        this.a = i;
        zv4 zv4Var = x06.b;
        this.b = zp9.e;
        this.f = -9223372036854775807L;
        this.h = w1d.F;
        this.i = yv8.B;
    }

    @Override
    public final Surface a() {
        tjf.q(this.j);
        c0d c0dVar = this.k.p;
        c0dVar.getClass();
        return c0dVar.j(0);
    }

    @Override
    public final void b() {
        long j = this.f;
        yv8 yv8Var = this.k;
        yv8Var.x = j;
        if (yv8Var.w >= j) {
            yv8Var.e.b();
            yv8Var.y = true;
        }
    }

    @Override
    public final boolean c() {
        if (this.j) {
            yv8 yv8Var = this.k;
            if (yv8Var.u == 0 && yv8Var.y && yv8Var.e.c()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void d() {
        if (!this.j) {
            return;
        }
        yv8 yv8Var = this.k;
        long j = yv8Var.w;
        yv8Var.b(false);
        c0d c0dVar = yv8Var.p;
        c0dVar.getClass();
        c0dVar.d();
        yv8Var.w = j;
    }

    @Override
    public final void e(float f) {
        yv8 yv8Var = this.k;
        yv8Var.j.c(f);
        yv8Var.e.e(f);
    }

    @Override
    public final void f(Surface surface, e5b e5bVar) {
        yv8 yv8Var = this.k;
        Pair pair = yv8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((e5b) yv8Var.t.second).equals(e5bVar)) {
            return;
        }
        yv8Var.t = Pair.create(surface, e5bVar);
        yv8Var.d(surface, e5bVar.a, e5bVar.b);
    }

    @Override
    public final boolean g(long j, x1d x1dVar) {
        long j2;
        long j3;
        int i;
        tjf.q(this.j);
        long j4 = j + this.e;
        yv8 yv8Var = this.k;
        uzc uzcVar = yv8Var.j;
        if (uzcVar.a == -9223372036854775807L) {
            j3 = -9223372036854775807L;
        } else {
            j3 = (long) (((j4 - j2) * uzcVar.c) + uzcVar.b);
        }
        if (j3 != -9223372036854775807L) {
            long j5 = yv8Var.i;
            if (j5 != -9223372036854775807L && j3 < j5 && (i = this.g) < 2) {
                this.g = i + 1;
                ((k07) x1dVar).b();
                return true;
            }
        }
        int i2 = yv8Var.z;
        if (i2 != -1 && i2 == yv8Var.A) {
            c0d c0dVar = yv8Var.p;
            c0dVar.getClass();
            if (c0dVar.g(0) < this.a) {
                c0d c0dVar2 = yv8Var.p;
                c0dVar2.getClass();
                if (c0dVar2.f(0)) {
                    this.f = j4;
                    ((k07) x1dVar).a(j4 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void h() {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.h();
        }
    }

    @Override
    public final void i() {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.i();
        }
    }

    @Override
    public final void j(long j) {
        this.e = j;
    }

    @Override
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override
    public final void l() {
        e5b e5bVar = e5b.c;
        int i = e5bVar.a;
        int i2 = e5bVar.b;
        yv8 yv8Var = this.k;
        yv8Var.d(null, i, i2);
        yv8Var.t = null;
    }

    @Override
    public final boolean m(defpackage.gx4 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vv8.m(gx4):boolean");
    }

    @Override
    public final void n(boolean z) {
        boolean z2 = this.j;
        yv8 yv8Var = this.k;
        if (z2) {
            c0d c0dVar = yv8Var.p;
            c0dVar.getClass();
            c0dVar.flush();
        }
        this.f = -9223372036854775807L;
        yv8Var.b(z);
    }

    @Override
    public final void o(List list) {
        if (!this.b.equals(list)) {
            this.b = x06.q(list);
            gx4 gx4Var = this.c;
            if (gx4Var != null) {
                x(gx4Var);
            }
        }
    }

    @Override
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override
    public final void q(boolean z) {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.q(z);
        }
    }

    @Override
    public final boolean r(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z && this.j) {
            z2 = true;
        } else {
            z2 = false;
        }
        yv8 yv8Var = this.k;
        ck3 ck3Var = yv8Var.e;
        if (z2 && yv8Var.u == 0) {
            z3 = true;
        }
        return ck3Var.a.b(z3);
    }

    @Override
    public final void release() {
        yv8 yv8Var = this.k;
        if (yv8Var.v == 2) {
            return;
        }
        a0c a0cVar = yv8Var.o;
        if (a0cVar != null) {
            a0cVar.h();
        }
        c0d c0dVar = yv8Var.p;
        if (c0dVar != null) {
            c0dVar.release();
        }
        yv8Var.t = null;
        yv8Var.v = (byte) 2;
    }

    @Override
    public final void s(izc izcVar) {
        yv8 yv8Var = this.k;
        yv8Var.q = izcVar;
        yv8Var.e.k = izcVar;
    }

    @Override
    public final void t(ci3 ci3Var) {
        this.h = ci3Var;
        this.i = gv3.a;
    }

    @Override
    public final boolean u() {
        return this.j;
    }

    @Override
    public final void v(int i, long j, gx4 gx4Var, List list) {
        long j2;
        tjf.q(this.j);
        this.b = x06.q(list);
        boolean z = true;
        this.d = true;
        this.c = gx4Var;
        yv8 yv8Var = this.k;
        yv8Var.x = -9223372036854775807L;
        yv8Var.y = false;
        x(gx4Var);
        long j3 = this.f;
        if (j3 != -9223372036854775807L) {
            z = false;
        }
        if (!yv8Var.d && !z) {
            return;
        }
        if (z) {
            j2 = -4611686018427387904L;
        } else {
            j2 = 1 + j3;
        }
        long j4 = j2;
        yv8Var.k.b(j4, new xv8(this.e + j, i, j4));
    }

    @Override
    public final void w() {
        yv8 yv8Var = this.k;
        ck3 ck3Var = yv8Var.e;
        if (yv8Var.k.u() == 0) {
            ck3Var.w();
            return;
        }
        js jsVar = new js();
        boolean z = true;
        while (yv8Var.k.u() > 0) {
            xv8 xv8Var = (xv8) yv8Var.k.m();
            xv8Var.getClass();
            if (z) {
                int i = xv8Var.b;
                if (i != 0 && i != 1) {
                    ck3Var.w();
                } else {
                    xv8Var = new xv8(xv8Var.a, 0, xv8Var.c);
                }
                z = false;
            }
            jsVar.b(xv8Var.c, xv8Var);
        }
        yv8Var.k = jsVar;
    }

    public final void x(gx4 gx4Var) {
        fx4 a = gx4Var.a();
        rq2 rq2Var = gx4Var.L;
        if (rq2Var == null || !rq2Var.f()) {
            rq2Var = rq2.h;
        }
        a.K = rq2Var;
        gx4 gx4Var2 = new gx4(a);
        int i = 1;
        if (!this.d) {
            i = 2;
        }
        int i2 = i;
        c0d c0dVar = this.k.p;
        c0dVar.getClass();
        c0dVar.l(0, i2, gx4Var2, this.b, 0L);
    }
}

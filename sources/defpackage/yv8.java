package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class yv8 implements b0d {
    public static final oc B = new oc((byte) 2);
    public int A;
    public final Context a;
    public final qw7 b;
    public final SparseArray c;
    public final boolean d;
    public final ck3 e;
    public final tv8 f;
    public final yzb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final uzc j;
    public js k = new js();
    public gx4 l;
    public final ntf m;
    public final zp9 n;
    public a0c o;
    public c0d p;
    public izc q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public yv8(it3 it3Var) {
        long j;
        this.a = (Context) it3Var.d;
        qw7 qw7Var = (qw7) it3Var.f;
        qw7Var.getClass();
        this.b = qw7Var;
        this.c = new SparseArray();
        zv4 zv4Var = x06.b;
        this.n = zp9.e;
        this.m = ntf.e;
        this.d = it3Var.a;
        yzb yzbVar = (yzb) it3Var.g;
        this.g = yzbVar;
        long j2 = it3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        uzc uzcVar = (uzc) it3Var.h;
        this.j = uzcVar;
        this.e = new ck3((tzc) it3Var.e, uzcVar, yzbVar);
        this.f = new tv8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new gx4(new fx4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((vv8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        js jsVar;
        if (this.v == 1) {
            this.u++;
            this.e.n(z);
            while (true) {
                int u = this.k.u();
                jsVar = this.k;
                if (u <= 1) {
                    break;
                }
                jsVar.m();
            }
            if (jsVar.u() == 1) {
                xv8 xv8Var = (xv8) this.k.m();
                xv8Var.getClass();
                this.r = xv8Var.a;
                this.s = xv8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            a0c a0cVar = this.o;
            a0cVar.getClass();
            a0cVar.f(new uo8(this, (byte) 20));
        }
    }

    @Override
    public final void c(jzc jzcVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            vv8 vv8Var = (vv8) it.next();
            vv8Var.i.execute(new m98(vv8Var, vv8Var.h, jzcVar, (byte) 18));
        }
    }

    public final void d(Surface surface, int i, int i2) {
        c0d c0dVar = this.p;
        if (c0dVar == null) {
            return;
        }
        ck3 ck3Var = this.e;
        if (surface != null) {
            c0dVar.p(new yyb(surface, i, i2, 0, false));
            ck3Var.f(surface, new e5b(i, i2));
            return;
        }
        c0dVar.p(null);
        ck3Var.l();
    }

    public final void e() {
        gx4 gx4Var = this.l;
        long j = this.r;
        int i = this.s;
        zv4 zv4Var = x06.b;
        this.e.v(i, j, gx4Var, zp9.e);
    }

    @Override
    public final void g(int i, int i2) {
        fx4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new gx4(a);
        e();
    }

    @Override
    public final void i(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                vv8 vv8Var = (vv8) it.next();
                vv8Var.i.execute(new uv8(vv8Var.h, (byte) 0));
            }
            if (z) {
                izc izcVar = this.q;
                if (izcVar != null) {
                    izcVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            xv8 xv8Var = (xv8) this.k.n(j);
            if (xv8Var != null) {
                this.r = xv8Var.a;
                this.s = xv8Var.b;
                e();
            }
            tv8 tv8Var = this.f;
            ck3 ck3Var = this.e;
            ck3Var.g(j, tv8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                ck3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void k(float f) {
        fx4 a = this.l.a();
        a.a(f);
        this.l = new gx4(a);
        e();
    }
}

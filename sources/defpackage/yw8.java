package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class yw8 implements n1d {
    public static final oc B = new oc((byte) 2);
    public int A;
    public final Context a;
    public final ex7 b;
    public final SparseArray c;
    public final boolean d;
    public final ek3 e;
    public final tw8 f;
    public final f1c g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final g1d j;
    public js k = new js();
    public ix4 l;
    public final wuf m;
    public final zq9 n;
    public h1c o;
    public o1d p;
    public u0d q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public yw8(kt3 kt3Var) {
        long j;
        this.a = (Context) kt3Var.d;
        ex7 ex7Var = (ex7) kt3Var.f;
        ex7Var.getClass();
        this.b = ex7Var;
        this.c = new SparseArray();
        bw4 bw4Var = b16.b;
        this.n = zq9.e;
        this.m = wuf.e;
        this.d = kt3Var.a;
        f1c f1cVar = (f1c) kt3Var.g;
        this.g = f1cVar;
        long j2 = kt3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        g1d g1dVar = (g1d) kt3Var.h;
        this.j = g1dVar;
        this.e = new ek3((f1d) kt3Var.e, g1dVar, f1cVar);
        this.f = new tw8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new ix4(new hx4());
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
            ((vw8) it.next()).getClass();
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
                xw8 xw8Var = (xw8) this.k.m();
                xw8Var.getClass();
                this.r = xw8Var.a;
                this.s = xw8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            h1c h1cVar = this.o;
            h1cVar.getClass();
            h1cVar.f(new aq8(this, (byte) 18));
        }
    }

    @Override
    public final void c(v0d v0dVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            vw8 vw8Var = (vw8) it.next();
            vw8Var.i.execute(new r98(vw8Var, vw8Var.h, v0dVar, (byte) 19));
        }
    }

    public final void d(Surface surface, int i, int i2) {
        o1d o1dVar = this.p;
        if (o1dVar == null) {
            return;
        }
        ek3 ek3Var = this.e;
        if (surface != null) {
            o1dVar.p(new f0c(surface, i, i2, 0, false));
            ek3Var.f(surface, new d6b(i, i2));
            return;
        }
        o1dVar.p(null);
        ek3Var.l();
    }

    public final void e() {
        ix4 ix4Var = this.l;
        long j = this.r;
        int i = this.s;
        bw4 bw4Var = b16.b;
        this.e.v(i, j, ix4Var, zq9.e);
    }

    @Override
    public final void g(int i, int i2) {
        hx4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new ix4(a);
        e();
    }

    @Override
    public final void i(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                vw8 vw8Var = (vw8) it.next();
                vw8Var.i.execute(new uw8(vw8Var.h, (byte) 0));
            }
            if (z) {
                u0d u0dVar = this.q;
                if (u0dVar != null) {
                    u0dVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            xw8 xw8Var = (xw8) this.k.n(j);
            if (xw8Var != null) {
                this.r = xw8Var.a;
                this.s = xw8Var.b;
                e();
            }
            tw8 tw8Var = this.f;
            ek3 ek3Var = this.e;
            ek3Var.g(j, tw8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                ek3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void k(float f) {
        hx4 a = this.l.a();
        a.a(f);
        this.l = new ix4(a);
        e();
    }
}

package defpackage;

import android.content.Context;
import java.util.List;
public final class y2d implements n1d {
    public final o1d a;
    public final Object b = new Object();
    public final jzb c;
    public final boolean d;
    public final long e;
    public int f;
    public int g;
    public final z2d h;

    public y2d(z2d z2dVar, Context context, m1d m1dVar, tq2 tq2Var, wuf wufVar, List list, jzb jzbVar, long j, boolean z) {
        this.h = z2dVar;
        this.c = jzbVar;
        this.d = z;
        this.e = j;
        o1d a = m1dVar.a(context, tq2Var, this, iv3.a, j, z);
        this.a = a;
        a.h(list);
        a.m(wufVar);
    }

    @Override
    public final void a(long j) {
        this.h.h = j;
        try {
            this.h.f.b();
        } catch (xe4 e) {
            this.c.accept(e);
        }
    }

    public final void b() {
        boolean z;
        int i;
        synchronized (this.b) {
            int i2 = this.g;
            if (i2 > 0 && (i = this.f) < -1) {
                z = true;
                this.f = i + 1;
                this.g = i2 - 1;
            } else {
                z = false;
            }
        }
        if (z) {
            this.a.k(-3L);
        }
    }

    @Override
    public final void c(v0d v0dVar) {
        this.c.accept(xe4.e(v0dVar));
    }

    @Override
    public final void g(int i, int i2) {
        f0c f0cVar;
        try {
            f0cVar = this.h.f.a(i, i2);
        } catch (xe4 e) {
            this.c.accept(e);
            f0cVar = null;
        }
        this.a.p(f0cVar);
    }

    @Override
    public final void i(long j, boolean z) {
        if (!this.d) {
            synchronized (this.b) {
                this.g++;
            }
            b();
        }
    }

    @Override
    public final void k(float f) {
    }
}

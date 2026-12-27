package defpackage;

import android.graphics.Color;
public class xn0 implements wn0 {
    public final krd a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public xn0(float f, int i, krd krdVar) {
        this.n = -1;
        this.r = qsd.b;
        this.a = krdVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public int E1() {
        a();
        if (b()) {
            return ord.u0(ord.ra, this.a);
        }
        return this.e;
    }

    @Override
    public int G0() {
        a();
        if (b() && Color.alpha(ord.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float J0() {
        if (b()) {
            return an.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public final float K0() {
        if (b()) {
            return an.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != qsd.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && ord.h1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (an.B(ord.u0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = qsd.b;
        this.d = ord.q1(this.c, ord.u0(this.b, this.a));
        if (c()) {
            this.f = 687865855;
            this.h = 352321535;
            this.e = 0;
            return;
        }
        this.f = -1;
        this.h = -1;
        this.e = 536870912;
    }

    @Override
    public int l() {
        a();
        return this.d;
    }

    @Override
    public int m0() {
        a();
        if (b() && Color.alpha(ord.u0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    @Override
    public final float o1() {
        return an.O(0.6f);
    }

    @Override
    public int p1() {
        if (b()) {
            return ord.u0(ord.sa, this.a);
        }
        return 0;
    }

    @Override
    public int z0() {
        if (b()) {
            return ord.u0(this.n, this.a);
        }
        return 0;
    }

    public xn0(int i, krd krdVar) {
        this(il6.e(262144) ? 0.85f : 0.76f, i, krdVar);
    }
}

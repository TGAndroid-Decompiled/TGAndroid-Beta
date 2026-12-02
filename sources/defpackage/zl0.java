package defpackage;

import android.graphics.Color;
public class zl0 implements yl0 {
    public final stb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public zl0(stb stbVar, int i, float f) {
        this.n = -1;
        this.r = vub.b;
        this.a = stbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override
    public final float B0() {
        if (b()) {
            return ol.O(2.25f);
        }
        return -1.0f;
    }

    @Override
    public int Q1() {
        a();
        return this.d;
    }

    @Override
    public int V() {
        a();
        if (b() && Color.alpha(xtb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.f;
    }

    public final void a() {
        if (this.r != vub.b) {
            d();
        }
    }

    public final boolean b() {
        if (this.n >= 0 && xtb.g1(this.a)) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (ol.B(xtb.v0(this.b, this.a)) < 0.721f) {
            return true;
        }
        return false;
    }

    public final void d() {
        this.r = vub.b;
        this.d = xtb.p1(this.c, xtb.v0(this.b, this.a));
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
    public final int m0() {
        if (b()) {
            return xtb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override
    public final int p1() {
        if (b()) {
            return xtb.v0(xtb.ya, this.a);
        }
        return 0;
    }

    @Override
    public int v0() {
        a();
        if (b() && Color.alpha(xtb.v0(this.n, this.a)) != 0) {
            return 0;
        }
        return this.h;
    }

    @Override
    public final float x0() {
        if (b()) {
            return ol.O(1.0f);
        }
        return -1.0f;
    }

    @Override
    public int x1() {
        a();
        if (b()) {
            return xtb.v0(xtb.xa, this.a);
        }
        return this.e;
    }

    public zl0(int i, stb stbVar) {
        this(stbVar, i, gc6.e(262144) ? 0.85f : 0.76f);
    }
}

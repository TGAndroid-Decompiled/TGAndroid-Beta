package defpackage;

import android.graphics.Color;
public final class xm0 extends vm0 {
    public final k0c s;

    public xm0(k0c k0cVar, k0c k0cVar2) {
        super(k0cVar);
        this.s = k0cVar2;
    }

    @Override
    public final int H0() {
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar)) {
            return p0c.u0(p0c.qa, k0cVar);
        }
        return 0;
    }

    @Override
    public final int P0() {
        int a = a(this.d);
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar) && Color.alpha(p0c.u0(p0c.qa, k0cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int P1() {
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar)) {
            return p0c.u0(p0c.ra, k0cVar);
        }
        return a(this.b);
    }

    @Override
    public final float b() {
        if (p0c.g1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final float c() {
        if (p0c.g1(this.s)) {
            return bm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int r0() {
        int a = a(this.c);
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar) && Color.alpha(p0c.u0(p0c.qa, k0cVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float x1() {
        return bm.O(0.6f);
    }

    @Override
    public final int y1() {
        k0c k0cVar = this.s;
        if (p0c.g1(k0cVar)) {
            return p0c.u0(p0c.sa, k0cVar);
        }
        return 0;
    }
}

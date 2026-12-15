package defpackage;

import android.graphics.Color;
public final class zm0 extends xm0 {
    public final ayb s;

    public zm0(ayb aybVar, ayb aybVar2) {
        super(aybVar);
        this.s = aybVar2;
    }

    @Override
    public final int A0() {
        int a = a(this.d);
        ayb aybVar = this.s;
        if (eyb.g1(aybVar) && Color.alpha(eyb.u0(eyb.qa, aybVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int M() {
        int a = a(this.c);
        ayb aybVar = this.s;
        if (eyb.g1(aybVar) && Color.alpha(eyb.u0(eyb.qa, aybVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float W0() {
        if (eyb.g1(this.s)) {
            return bm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float c1() {
        return bm.O(0.6f);
    }

    @Override
    public final int g1() {
        ayb aybVar = this.s;
        if (eyb.g1(aybVar)) {
            return eyb.u0(eyb.sa, aybVar);
        }
        return 0;
    }

    @Override
    public final int h1() {
        ayb aybVar = this.s;
        if (eyb.g1(aybVar)) {
            return eyb.u0(eyb.ra, aybVar);
        }
        return a(this.b);
    }

    @Override
    public final int j0() {
        ayb aybVar = this.s;
        if (eyb.g1(aybVar)) {
            return eyb.u0(eyb.qa, aybVar);
        }
        return 0;
    }

    @Override
    public final float r0() {
        if (eyb.g1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }
}

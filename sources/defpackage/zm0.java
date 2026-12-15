package defpackage;

import android.graphics.Color;
public final class zm0 extends xm0 {
    public final cyb s;

    public zm0(cyb cybVar, cyb cybVar2) {
        super(cybVar);
        this.s = cybVar2;
    }

    @Override
    public final int A0() {
        int a = a(this.d);
        cyb cybVar = this.s;
        if (gyb.g1(cybVar) && Color.alpha(gyb.u0(gyb.qa, cybVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int M() {
        int a = a(this.c);
        cyb cybVar = this.s;
        if (gyb.g1(cybVar) && Color.alpha(gyb.u0(gyb.qa, cybVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float W0() {
        if (gyb.g1(this.s)) {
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
        cyb cybVar = this.s;
        if (gyb.g1(cybVar)) {
            return gyb.u0(gyb.sa, cybVar);
        }
        return 0;
    }

    @Override
    public final int h1() {
        cyb cybVar = this.s;
        if (gyb.g1(cybVar)) {
            return gyb.u0(gyb.ra, cybVar);
        }
        return a(this.b);
    }

    @Override
    public final int j0() {
        cyb cybVar = this.s;
        if (gyb.g1(cybVar)) {
            return gyb.u0(gyb.qa, cybVar);
        }
        return 0;
    }

    @Override
    public final float r0() {
        if (gyb.g1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }
}

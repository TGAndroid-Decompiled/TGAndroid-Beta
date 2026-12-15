package defpackage;

import android.graphics.Color;
public final class zm0 extends xm0 {
    public final yxb s;

    public zm0(yxb yxbVar, yxb yxbVar2) {
        super(yxbVar);
        this.s = yxbVar2;
    }

    @Override
    public final int A0() {
        int a = a(this.d);
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar) && Color.alpha(cyb.u0(cyb.qa, yxbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int M() {
        int a = a(this.c);
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar) && Color.alpha(cyb.u0(cyb.qa, yxbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float W0() {
        if (cyb.g1(this.s)) {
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
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar)) {
            return cyb.u0(cyb.sa, yxbVar);
        }
        return 0;
    }

    @Override
    public final int h1() {
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar)) {
            return cyb.u0(cyb.ra, yxbVar);
        }
        return a(this.b);
    }

    @Override
    public final int j0() {
        yxb yxbVar = this.s;
        if (cyb.g1(yxbVar)) {
            return cyb.u0(cyb.qa, yxbVar);
        }
        return 0;
    }

    @Override
    public final float r0() {
        if (cyb.g1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }
}

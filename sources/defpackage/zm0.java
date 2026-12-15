package defpackage;

import android.graphics.Color;
public final class zm0 extends xm0 {
    public final rxb s;

    public zm0(rxb rxbVar, rxb rxbVar2) {
        super(rxbVar);
        this.s = rxbVar2;
    }

    @Override
    public final int A0() {
        int a = a(this.d);
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar) && Color.alpha(vxb.u0(vxb.qa, rxbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int M() {
        int a = a(this.c);
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar) && Color.alpha(vxb.u0(vxb.qa, rxbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float W0() {
        if (vxb.g1(this.s)) {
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
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar)) {
            return vxb.u0(vxb.sa, rxbVar);
        }
        return 0;
    }

    @Override
    public final int h1() {
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar)) {
            return vxb.u0(vxb.ra, rxbVar);
        }
        return a(this.b);
    }

    @Override
    public final int j0() {
        rxb rxbVar = this.s;
        if (vxb.g1(rxbVar)) {
            return vxb.u0(vxb.qa, rxbVar);
        }
        return 0;
    }

    @Override
    public final float r0() {
        if (vxb.g1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }
}

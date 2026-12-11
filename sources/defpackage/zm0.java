package defpackage;

import android.graphics.Color;
public final class zm0 extends xm0 {
    public final ewb s;

    public zm0(ewb ewbVar, ewb ewbVar2) {
        super(ewbVar);
        this.s = ewbVar2;
    }

    @Override
    public final float B0() {
        if (jwb.i1(this.s)) {
            return am.O(1.0f);
        }
        return this.r;
    }

    @Override
    public final int F0() {
        int a = a(this.d);
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar) && Color.alpha(jwb.w0(jwb.wa, ewbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int F1() {
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar)) {
            return jwb.w0(jwb.xa, ewbVar);
        }
        return a(this.b);
    }

    @Override
    public final int U() {
        int a = a(this.c);
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar) && Color.alpha(jwb.w0(jwb.wa, ewbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float i1() {
        if (jwb.i1(this.s)) {
            return am.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final float r1() {
        return am.O(0.6f);
    }

    @Override
    public final int s1() {
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar)) {
            return jwb.w0(jwb.ya, ewbVar);
        }
        return 0;
    }

    @Override
    public final int t0() {
        ewb ewbVar = this.s;
        if (jwb.i1(ewbVar)) {
            return jwb.w0(jwb.wa, ewbVar);
        }
        return 0;
    }
}

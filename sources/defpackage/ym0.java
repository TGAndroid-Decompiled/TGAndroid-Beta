package defpackage;

import android.graphics.Color;
public final class ym0 extends wm0 {
    public final iwb s;

    public ym0(iwb iwbVar, iwb iwbVar2) {
        super(iwbVar);
        this.s = iwbVar2;
    }

    @Override
    public final int C0() {
        int a = a(this.d);
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar) && Color.alpha(nwb.w0(nwb.wa, iwbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final int E1() {
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar)) {
            return nwb.w0(nwb.xa, iwbVar);
        }
        return a(this.b);
    }

    @Override
    public final int U() {
        int a = a(this.c);
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar) && Color.alpha(nwb.w0(nwb.wa, iwbVar)) != 0) {
            return 0;
        }
        return a;
    }

    @Override
    public final float h1() {
        if (nwb.i1(this.s)) {
            return bm.O(2.25f);
        }
        return this.n;
    }

    @Override
    public final int p0() {
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar)) {
            return nwb.w0(nwb.wa, iwbVar);
        }
        return 0;
    }

    @Override
    public final float q1() {
        return bm.O(0.6f);
    }

    @Override
    public final int r1() {
        iwb iwbVar = this.s;
        if (nwb.i1(iwbVar)) {
            return nwb.w0(nwb.ya, iwbVar);
        }
        return 0;
    }

    @Override
    public final float t0() {
        if (nwb.i1(this.s)) {
            return bm.O(1.0f);
        }
        return this.r;
    }
}

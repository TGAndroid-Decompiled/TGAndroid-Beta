package defpackage;

import android.content.Context;
public final class xw5 extends grb {
    public final yw5 E;
    public final gw3 x;
    public boolean y;

    public xw5(yw5 yw5Var, Context context) {
        super(context);
        this.E = yw5Var;
        this.x = new gw3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gw3 gw3Var = this.x;
        pl.r(gw3Var);
        if (this.y) {
            pl.f3(gw3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pl.r(this.x);
    }
}

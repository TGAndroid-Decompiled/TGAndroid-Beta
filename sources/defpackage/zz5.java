package defpackage;

import android.content.Context;
public final class zz5 extends wxb {
    public final a06 E;
    public final gx3 x;
    public boolean y;

    public zz5(a06 a06Var, Context context) {
        super(context);
        this.E = a06Var;
        this.x = new gx3(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx3 gx3Var = this.x;
        bm.r(gx3Var);
        if (this.y) {
            bm.h3(gx3Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bm.r(this.x);
    }
}

package defpackage;

import android.content.Context;
public final class z56 extends s5c {
    public final a66 H;
    public final z04 x;
    public boolean y;

    public z56(a66 a66Var, Context context) {
        super(context);
        this.H = a66Var;
        this.x = new z04(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z04 z04Var = this.x;
        cn.r(z04Var);
        if (this.y) {
            cn.h3(z04Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.x);
    }
}

package defpackage;

import android.content.Context;
public final class w56 extends m4c {
    public final x56 H;
    public final x04 x;
    public boolean y;

    public w56(x56 x56Var, Context context) {
        super(context);
        this.H = x56Var;
        this.x = new x04(this, (byte) 18);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x04 x04Var = this.x;
        cn.r(x04Var);
        if (this.y) {
            cn.h3(x04Var, 500L);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.x);
    }
}

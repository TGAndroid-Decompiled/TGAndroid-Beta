package defpackage;

import android.app.Activity;
public final class xf5 extends j86 {
    public final yf5 O2;

    public xf5(yf5 yf5Var, yf5 yf5Var2, Activity activity, int i, int i2, stb stbVar) {
        super(i, i2, stbVar, activity, yf5Var2);
        this.O2 = yf5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.O2.C0 = false;
    }

    @Override
    public final void i0() {
        this.O2.C0 = false;
    }
}

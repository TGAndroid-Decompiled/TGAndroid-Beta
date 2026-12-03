package defpackage;

import android.app.Activity;
public final class yf5 extends k86 {
    public final zf5 O2;

    public yf5(zf5 zf5Var, zf5 zf5Var2, Activity activity, int i, int i2, stb stbVar) {
        super(i, i2, stbVar, activity, zf5Var2);
        this.O2 = zf5Var;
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

package defpackage;

import android.app.Activity;
public final class yf5 extends z76 {
    public final zf5 R2;

    public yf5(zf5 zf5Var, zf5 zf5Var2, Activity activity, int i, int i2, wue wueVar) {
        super(i, i2, wueVar, activity, zf5Var2);
        this.R2 = zf5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override
    public final void i0() {
        this.R2.F0 = false;
    }
}

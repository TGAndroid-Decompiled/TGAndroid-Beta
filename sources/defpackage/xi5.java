package defpackage;

import android.app.Activity;
public final class xi5 extends kb6 {
    public final yi5 R2;

    public xi5(yi5 yi5Var, yi5 yi5Var2, Activity activity, int i, int i2, ule uleVar) {
        super(i, i2, uleVar, activity, yi5Var2);
        this.R2 = yi5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.R2.F0 = false;
    }

    @Override
    public final void j0() {
        this.R2.F0 = false;
    }
}

package defpackage;

import android.app.Activity;
public final class wd5 extends j66 {
    public final xd5 S2;

    public wd5(xd5 xd5Var, xd5 xd5Var2, Activity activity, int i, int i2, wqb wqbVar) {
        super(i, i2, wqbVar, activity, xd5Var2);
        this.S2 = xd5Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.S2.C0 = false;
    }

    @Override
    public final void w() {
        this.S2.C0 = false;
    }
}

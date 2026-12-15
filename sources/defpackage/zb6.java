package defpackage;

import android.content.Context;
public final class zb6 extends r79 {
    public final cc6 p1;

    public zb6(cc6 cc6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = cc6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

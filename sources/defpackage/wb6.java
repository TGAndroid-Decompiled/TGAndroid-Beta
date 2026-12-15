package defpackage;

import android.content.Context;
public final class wb6 extends o79 {
    public final zb6 p1;

    public wb6(zb6 zb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = zb6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

package defpackage;

import android.content.Context;
public final class ya6 extends k69 {
    public final bb6 p1;

    public ya6(bb6 bb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = bb6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

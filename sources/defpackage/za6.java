package defpackage;

import android.content.Context;
public final class za6 extends u69 {
    public final cb6 p1;

    public za6(cb6 cb6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = cb6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

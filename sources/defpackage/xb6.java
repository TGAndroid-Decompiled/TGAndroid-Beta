package defpackage;

import android.content.Context;
public final class xb6 extends p79 {
    public final ac6 p1;

    public xb6(ac6 ac6Var, Context context, String str, String str2, String str3) {
        super(context, str, str2, str3, false);
        this.p1 = ac6Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.p1.F = null;
    }
}

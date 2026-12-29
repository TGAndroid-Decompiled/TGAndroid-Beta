package defpackage;

import android.app.Activity;
public final class x1f extends h2f {
    public final so1 f2;

    public x1f(Activity activity, String str, String str2, g8c g8cVar, int i, qoc qocVar, so1 so1Var) {
        super(activity, str, str2, null, null, g8cVar, i, false, qocVar);
        this.f2 = so1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.f2.run();
    }
}

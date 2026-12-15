package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class yf8 extends a {
    public final eg8 I1;

    public yf8(eg8 eg8Var, Activity activity) {
        super(activity, null);
        this.I1 = eg8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}

package defpackage;

import android.app.Activity;
import org.telegram.ui.ActionBar.a;
public final class we8 extends a {
    public final cf8 I1;

    public we8(cf8 cf8Var, Activity activity) {
        super(activity, null);
        this.I1 = cf8Var;
    }

    @Override
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}

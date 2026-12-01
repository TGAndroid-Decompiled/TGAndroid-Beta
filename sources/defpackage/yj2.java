package defpackage;

import android.app.Activity;
import android.widget.LinearLayout;
public final class yj2 extends LinearLayout {
    public final bk2 a;

    public yj2(bk2 bk2Var, Activity activity) {
        super(activity);
        this.a = bk2Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}

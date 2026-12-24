package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class zj5 extends View {
    public final yl5 a;

    public zj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = yl5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}

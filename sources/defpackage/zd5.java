package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class zd5 extends View {
    public final xf5 a;

    public zd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = xf5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}

package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class zc5 extends View {
    public final xe5 a;

    public zc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = xe5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}

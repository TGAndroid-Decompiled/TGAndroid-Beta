package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class xd5 extends View {
    public final vf5 a;

    public xd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = vf5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}

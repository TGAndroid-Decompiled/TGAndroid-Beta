package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
public final class wd5 extends View {
    public final uf5 a;

    public wd5(uf5 uf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = uf5Var;
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}

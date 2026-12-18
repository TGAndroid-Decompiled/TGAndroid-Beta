package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class yw1 extends t3b {
    public boolean R0;
    public final zw1 S0;

    public yw1(zw1 zw1Var, Activity activity) {
        super(activity);
        this.S0 = zw1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cm.M(4.0f) + getTextWidth();
            zw1 zw1Var = this.S0;
            zw1Var.Y2 = M;
            NumberTextView numberTextView = zw1Var.X2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}

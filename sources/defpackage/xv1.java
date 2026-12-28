package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class xv1 extends hua {
    public boolean R0;
    public final yv1 S0;

    public xv1(yv1 yv1Var, Activity activity) {
        super(activity);
        this.S0 = yv1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = nm.M(4.0f) + getTextWidth();
            yv1 yv1Var = this.S0;
            yv1Var.Z2 = M;
            NumberTextView numberTextView = yv1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}

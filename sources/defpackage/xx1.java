package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class xx1 extends p5b {
    public boolean R0;
    public final yx1 S0;

    public xx1(yx1 yx1Var, Activity activity) {
        super(activity);
        this.S0 = yx1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cn.M(4.0f) + getTextWidth();
            yx1 yx1Var = this.S0;
            yx1Var.Z2 = M;
            NumberTextView numberTextView = yx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}

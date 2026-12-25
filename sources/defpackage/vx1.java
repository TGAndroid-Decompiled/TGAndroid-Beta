package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class vx1 extends q4b {
    public boolean R0;
    public final wx1 S0;

    public vx1(wx1 wx1Var, Activity activity) {
        super(activity);
        this.S0 = wx1Var;
        this.R0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.R0 && getVisibility() == 0) {
            int M = cn.M(4.0f) + getTextWidth();
            wx1 wx1Var = this.S0;
            wx1Var.Z2 = M;
            NumberTextView numberTextView = wx1Var.Y2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}

package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class yv1 extends xxa {
    public boolean O0;
    public final zv1 P0;

    public yv1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.P0 = zv1Var;
        this.O0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.O0 && getVisibility() == 0) {
            int M = bm.M(4.0f) + getTextWidth();
            zv1 zv1Var = this.P0;
            zv1Var.W2 = M;
            NumberTextView numberTextView = zv1Var.V2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(M);
            }
        }
    }
}

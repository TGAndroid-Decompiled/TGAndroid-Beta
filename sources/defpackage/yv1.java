package defpackage;

import android.app.Activity;
import org.telegram.ui.Components.NumberTextView;
public final class yv1 extends yoa {
    public boolean N0;
    public final zv1 O0;

    public yv1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.O0 = zv1Var;
        this.N0 = true;
    }

    @Override
    public final void d(int i) {
        super.d(i);
        if (this.N0 && getVisibility() == 0) {
            int L = hm.L(4.0f) + getTextWidth();
            zv1 zv1Var = this.O0;
            zv1Var.V2 = L;
            NumberTextView numberTextView = zv1Var.U2;
            if (numberTextView != null) {
                numberTextView.setTranslationX(L);
            }
        }
    }
}

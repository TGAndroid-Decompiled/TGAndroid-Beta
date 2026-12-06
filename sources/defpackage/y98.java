package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class y98 extends aa8 {
    public int H;
    public final wa8 I;

    public y98(wa8 wa8Var, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.I = wa8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        wa8 wa8Var = this.I;
        if (wa8Var.getParentActivity() != null) {
            ul.m3(wa8Var.getParentActivity(), wa8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = wa8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = wa8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        wa8Var.K0();
        wa8Var.D0();
    }
}

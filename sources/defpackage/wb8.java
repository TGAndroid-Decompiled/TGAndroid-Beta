package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class wb8 extends yb8 {
    public int H;
    public final uc8 I;

    public wb8(uc8 uc8Var, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.I = uc8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        uc8 uc8Var = this.I;
        if (uc8Var.getParentActivity() != null) {
            bm.n3(uc8Var.getParentActivity(), uc8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = uc8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = uc8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        uc8Var.L0();
        uc8Var.E0();
    }
}

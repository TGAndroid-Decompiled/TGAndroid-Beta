package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
public final class zb8 extends bc8 {
    public int H;
    public final xc8 I;

    public zb8(xc8 xc8Var, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.I = xc8Var;
        this.H = 0;
    }

    @Override
    public final void a() {
        xc8 xc8Var = this.I;
        if (xc8Var.getParentActivity() != null) {
            bm.n3(xc8Var.getParentActivity(), xc8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = xc8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = xc8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        xc8Var.L0();
        xc8Var.E0();
    }
}

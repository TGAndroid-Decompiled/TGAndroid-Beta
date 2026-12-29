package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class z06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final byte a0 = 0;
    public final Object b0;

    public z06(h16 h16Var, Context context, ule uleVar, int i) {
        super(2131232598, i, uleVar, context);
        this.b0 = h16Var;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a0) {
            case 1:
                super.onAttachedToWindow();
                qi6.a((axe) ((odf) this.b0).k);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a0) {
            case 1:
                super.onDetachedFromWindow();
                qi6.m.remove((axe) ((odf) this.b0).k);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a0) {
            case 0:
                h16 h16Var = (h16) this.b0;
                if (this == h16Var.H && (i3 = h16Var.p0) > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public z06(odf odfVar, ContextThemeWrapper contextThemeWrapper) {
        super(0, 0, null, contextThemeWrapper);
        this.b0 = odfVar;
    }
}

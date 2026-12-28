package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class y06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final g16 a0;

    public y06(g16 g16Var, Context context, wie wieVar, int i) {
        super(2131232598, i, wieVar, context);
        this.a0 = g16Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        g16 g16Var = this.a0;
        if (this == g16Var.H && (i3 = g16Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

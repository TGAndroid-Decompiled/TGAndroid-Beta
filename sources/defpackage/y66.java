package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class y66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final g76 a0;

    public y66(g76 g76Var, Context context, h8c h8cVar, int i) {
        super(2131232598, i, h8cVar, context);
        this.a0 = g76Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        g76 g76Var = this.a0;
        if (this == g76Var.H && (i3 = g76Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

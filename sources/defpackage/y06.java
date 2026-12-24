package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class y06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final g16 U;

    public y06(g16 g16Var, Context context, k0c k0cVar, int i) {
        super(2131232597, i, k0cVar, context);
        this.U = g16Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        g16 g16Var = this.U;
        if (this == g16Var.H && (i3 = g16Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

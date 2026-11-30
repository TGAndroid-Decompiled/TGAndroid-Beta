package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class zu5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final gv5 U;

    public zu5(gv5 gv5Var, Context context, kqb kqbVar, int i) {
        super(2131232586, i, kqbVar, context);
        this.U = gv5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        gv5 gv5Var = this.U;
        if (this == gv5Var.F && (i3 = gv5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

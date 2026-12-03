package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final dy5 U;

    public wx5(dy5 dy5Var, Context context, stb stbVar, int i) {
        super(2131232587, i, stbVar, context);
        this.U = dy5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        dy5 dy5Var = this.U;
        if (this == dy5Var.F && (i3 = dy5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

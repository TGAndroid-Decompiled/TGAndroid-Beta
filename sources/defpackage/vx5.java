package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final cy5 U;

    public vx5(cy5 cy5Var, Context context, stb stbVar, int i) {
        super(2131232587, i, stbVar, context);
        this.U = cy5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        cy5 cy5Var = this.U;
        if (this == cy5Var.F && (i3 = cy5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}

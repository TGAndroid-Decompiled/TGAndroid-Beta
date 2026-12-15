package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final mf0 a;
    public final dd6 b;
    public final dd6 c;

    public z31(Context context, rxb rxbVar) {
        super(context, rxbVar);
        int i = vxb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(vxb.oj));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, x2f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = vxb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        dd6 dd6Var = new dd6(context, null);
        this.b = dd6Var;
        dd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.X(dd6Var, i, rxbVar);
        dd6Var.setTextSize(1, 14.0f);
        dd6Var.setTypeface(bm.o());
        linearLayout.addView(dd6Var);
        dd6 dd6Var2 = new dd6(context, null);
        this.c = dd6Var2;
        dd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        xyb.X(dd6Var2, i, rxbVar);
        xyb.G(dd6Var2, i2, rxbVar);
        dd6Var2.setTypeface(Typeface.SANS_SERIF);
        dd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(dd6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

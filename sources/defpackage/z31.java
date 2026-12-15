package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final mf0 a;
    public final id6 b;
    public final id6 c;

    public z31(Context context, cyb cybVar) {
        super(context, cybVar);
        int i = gyb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(gyb.oj));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, l3f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = gyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.X(id6Var, i, cybVar);
        id6Var.setTextSize(1, 14.0f);
        id6Var.setTypeface(bm.o());
        linearLayout.addView(id6Var);
        id6 id6Var2 = new id6(context, null);
        this.c = id6Var2;
        id6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        izb.X(id6Var2, i, cybVar);
        izb.G(id6Var2, i2, cybVar);
        id6Var2.setTypeface(Typeface.SANS_SERIF);
        id6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(id6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

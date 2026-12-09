package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final lf0 a;
    public final ic6 b;
    public final ic6 c;

    public z31(Context context, iwb iwbVar) {
        super(context, iwbVar);
        int i = nwb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(nwb.uj));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, k1f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = nwb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.X(ic6Var, i, iwbVar);
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setTypeface(bm.o());
        linearLayout.addView(ic6Var);
        ic6 ic6Var2 = new ic6(context, null);
        this.c = ic6Var2;
        ic6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        lxb.X(ic6Var2, i, iwbVar);
        lxb.G(ic6Var2, i2, iwbVar);
        ic6Var2.setTypeface(Typeface.SANS_SERIF);
        ic6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ic6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

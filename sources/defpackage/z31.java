package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final mf0 a;
    public final gd6 b;
    public final gd6 c;

    public z31(Context context, ayb aybVar) {
        super(context, aybVar);
        int i = eyb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(eyb.oj));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, j3f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = eyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.X(gd6Var, i, aybVar);
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setTypeface(bm.o());
        linearLayout.addView(gd6Var);
        gd6 gd6Var2 = new gd6(context, null);
        this.c = gd6Var2;
        gd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        gzb.X(gd6Var2, i, aybVar);
        gzb.G(gd6Var2, i2, aybVar);
        gd6Var2.setTypeface(Typeface.SANS_SERIF);
        gd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(gd6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

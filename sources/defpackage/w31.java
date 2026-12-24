package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class w31 extends w21 {
    public final mf0 a;
    public final ud6 b;
    public final ud6 c;

    public w31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        int i = p0c.qj;
        getThemedColor(i);
        setBackground(getThemedColor(p0c.oj));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, n6f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = p0c.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n6f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.X(ud6Var, i, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setTypeface(bm.o());
        linearLayout.addView(ud6Var);
        ud6 ud6Var2 = new ud6(context, null);
        this.c = ud6Var2;
        ud6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        r1c.X(ud6Var2, i, k0cVar);
        r1c.G(ud6Var2, i2, k0cVar);
        ud6Var2.setTypeface(Typeface.SANS_SERIF);
        ud6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(ud6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

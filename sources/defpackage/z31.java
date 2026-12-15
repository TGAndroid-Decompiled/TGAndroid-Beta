package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final mf0 a;
    public final fd6 b;
    public final fd6 c;

    public z31(Context context, yxb yxbVar) {
        super(context, yxbVar);
        int i = cyb.qj;
        getThemedColor(i);
        setBackground(getThemedColor(cyb.oj));
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, h3f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = cyb.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        ezb.X(fd6Var, i, yxbVar);
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setTypeface(bm.o());
        linearLayout.addView(fd6Var);
        fd6 fd6Var2 = new fd6(context, null);
        this.c = fd6Var2;
        fd6Var2.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
        ezb.X(fd6Var2, i, yxbVar);
        ezb.G(fd6Var2, i2, yxbVar);
        fd6Var2.setTypeface(Typeface.SANS_SERIF);
        fd6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(fd6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

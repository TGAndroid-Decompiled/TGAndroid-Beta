package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class z31 extends z21 {
    public final lf0 a;
    public final hc6 b;
    public final hc6 c;

    public z31(Context context, ewb ewbVar) {
        super(context, ewbVar);
        int i = jwb.wj;
        getThemedColor(i);
        setBackground(getThemedColor(jwb.uj));
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = jwb.vj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.X(hc6Var, i, ewbVar);
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setTypeface(am.o());
        linearLayout.addView(hc6Var);
        hc6 hc6Var2 = new hc6(context, null);
        this.c = hc6Var2;
        hc6Var2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
        hxb.X(hc6Var2, i, ewbVar);
        hxb.G(hc6Var2, i2, ewbVar);
        hc6Var2.setTypeface(Typeface.SANS_SERIF);
        hc6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(hc6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

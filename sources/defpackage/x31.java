package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.LinearLayout;
public final class x31 extends y21 {
    public final wf0 a;
    public final aa6 b;
    public final aa6 c;

    public x31(Context context, wue wueVar) {
        super(context, wueVar);
        int i = ave.qj;
        getThemedColor(i);
        setBackground(getThemedColor(ave.oj));
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        addView(wf0Var, g2i.i(32.0f, 32.0f, 8388627, 12.0f, 0.0f, 12.0f, 0.0f));
        getThemedColor(i);
        int i2 = ave.pj;
        getThemedColor(i2);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 8.0f, 8.0f));
        aa6 aa6Var = new aa6(context, null);
        this.b = aa6Var;
        aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.X(aa6Var, i, wueVar);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setTypeface(pm.o());
        linearLayout.addView(aa6Var);
        aa6 aa6Var2 = new aa6(context, null);
        this.c = aa6Var2;
        aa6Var2.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
        bwe.X(aa6Var2, i, wueVar);
        bwe.G(aa6Var2, i2, wueVar);
        aa6Var2.setTypeface(Typeface.SANS_SERIF);
        aa6Var2.setTextSize(1, 13.0f);
        linearLayout.addView(aa6Var2);
    }

    @Override
    public CharSequence getAccessibilityText() {
        return ((Object) this.b.getText()) + ".\n" + ((Object) this.c.getText());
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class x88 extends LinearLayout implements otb {
    public final ma6 a;
    public final ma6 b;
    public final z88 c;

    public x88(z88 z88Var, Context context) {
        super(context);
        rtb rtbVar;
        int i;
        rtb rtbVar2;
        this.c = z88Var;
        setOrientation(1);
        int i2 = wtb.d6;
        g98 g98Var = z88Var.q0;
        uub.h(i2, g98Var.getResourceProvider(), this);
        af0 af0Var = new af0(getContext());
        af0Var.setImageDrawable(new k79(2131624316, ol.M(120.0f), ol.M(120.0f)));
        addView(af0Var, sye.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = wtb.y6;
        rtbVar = ((e) g98Var).resourceProvider;
        ma6 a = t6f.a(context2, 14.0f, i3, false, rtbVar);
        this.a = a;
        a.setGravity(17);
        if (!z88Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(of6.M0(i, null));
        addView(a, sye.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = wtb.Xc;
        rtbVar2 = ((e) g98Var).resourceProvider;
        ma6 a2 = t6f.a(context3, 14.0f, i4, false, rtbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(ol.G2(ol.O2(of6.M0(2131750034, null), -1, 0, new u58(this, (byte) 5), null), true, ol.M(2.6666667f), ol.M(1.33f), 1.0f, 2131232249));
        addView(a2, sye.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        g98 g98Var = this.c.q0;
        setBackgroundColor(g98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(g98Var.getThemedColor(wtb.y6));
        int i = wtb.Xc;
        int themedColor = g98Var.getThemedColor(i);
        ma6 ma6Var = this.b;
        ma6Var.setTextColor(themedColor);
        ma6Var.setLinkTextColor(g98Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

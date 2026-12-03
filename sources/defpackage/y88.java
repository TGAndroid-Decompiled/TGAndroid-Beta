package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class y88 extends LinearLayout implements ptb {
    public final oa6 a;
    public final oa6 b;
    public final a98 c;

    public y88(a98 a98Var, Context context) {
        super(context);
        stb stbVar;
        int i;
        stb stbVar2;
        this.c = a98Var;
        setOrientation(1);
        int i2 = wtb.d6;
        h98 h98Var = a98Var.q0;
        uub.h(i2, h98Var.getResourceProvider(), this);
        bf0 bf0Var = new bf0(getContext());
        bf0Var.setImageDrawable(new l79(2131624316, pl.M(120.0f), pl.M(120.0f)));
        addView(bf0Var, sye.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = wtb.y6;
        stbVar = ((e) h98Var).resourceProvider;
        oa6 a = t6f.a(context2, 14.0f, i3, false, stbVar);
        this.a = a;
        a.setGravity(17);
        if (!a98Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(qf6.M0(i, null));
        addView(a, sye.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = wtb.Xc;
        stbVar2 = ((e) h98Var).resourceProvider;
        oa6 a2 = t6f.a(context3, 14.0f, i4, false, stbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(pl.H2(pl.P2(qf6.M0(2131750034, null), -1, 0, new v58(this, (byte) 5), null), true, pl.M(2.6666667f), pl.M(1.33f), 1.0f, 2131232249));
        addView(a2, sye.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        h98 h98Var = this.c.q0;
        setBackgroundColor(h98Var.getThemedColor(wtb.d6));
        this.a.setTextColor(h98Var.getThemedColor(wtb.y6));
        int i = wtb.Xc;
        int themedColor = h98Var.getThemedColor(i);
        oa6 oa6Var = this.b;
        oa6Var.setTextColor(themedColor);
        oa6Var.setLinkTextColor(h98Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

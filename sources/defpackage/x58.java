package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class x58 extends LinearLayout implements hqb {
    public final s76 a;
    public final s76 b;
    public final z58 c;

    public x58(z58 z58Var, Context context) {
        super(context);
        kqb kqbVar;
        int i;
        kqb kqbVar2;
        this.c = z58Var;
        setOrientation(1);
        int i2 = pqb.d6;
        g68 g68Var = z58Var.q0;
        nrb.h(i2, g68Var.getResourceProvider(), this);
        de0 de0Var = new de0(getContext());
        de0Var.setImageDrawable(new j49(2131624316, gl.M(120.0f), gl.M(120.0f)));
        addView(de0Var, que.t(120, 120, 1, 0, 6, 0, 0));
        Context context2 = getContext();
        int i3 = pqb.y6;
        kqbVar = ((e) g68Var).resourceProvider;
        s76 a = y2f.a(context2, 14.0f, i3, false, kqbVar);
        this.a = a;
        a.setGravity(17);
        if (!z58Var.n0) {
            i = 2131750033;
        } else {
            i = 2131750032;
        }
        a.setText(sc6.M0(i, null));
        addView(a, que.t(-1, -2, 1, 64, 8, 64, 8));
        Context context3 = getContext();
        int i4 = pqb.Xc;
        kqbVar2 = ((e) g68Var).resourceProvider;
        s76 a2 = y2f.a(context3, 14.0f, i4, false, kqbVar2);
        this.b = a2;
        a2.setGravity(17);
        a2.setText(gl.G2(gl.O2(sc6.M0(2131750034, null), -1, 0, new h58(this, (byte) 1), null), true, gl.M(2.6666667f), gl.M(1.33f), 1.0f, 2131232249));
        addView(a2, que.t(-1, -2, 1, 32, 4, 32, 24));
    }

    @Override
    public final void updateColors() {
        g68 g68Var = this.c.q0;
        setBackgroundColor(g68Var.getThemedColor(pqb.d6));
        this.a.setTextColor(g68Var.getThemedColor(pqb.y6));
        int i = pqb.Xc;
        int themedColor = g68Var.getThemedColor(i);
        s76 s76Var = this.b;
        s76Var.setTextColor(themedColor);
        s76Var.setLinkTextColor(g68Var.getThemedColor(i));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class za1 extends FrameLayout implements rle {
    public final l59 a;
    public final d69 b;
    public bxb c;

    public za1(Context context) {
        super(context);
        int i;
        int M;
        String M0 = fj6.M0(2131742852, null);
        d69 d69Var = new d69(context);
        this.b = d69Var;
        int ceil = (int) Math.ceil(d69Var.getPaint().measureText(M0));
        l59 l59Var = new l59(context, null);
        this.a = l59Var;
        l59Var.Q0 = true;
        l59Var.I0 = true;
        if (fj6.a0) {
            i = nm.M(44.0f) + ceil;
        } else {
            i = 0;
        }
        if (fj6.a0) {
            M = 0;
        } else {
            M = nm.M(44.0f) + ceil;
        }
        l59Var.setPadding(i, 0, M, 0);
        l59Var.e0 = 0;
        l59Var.f0 = -nm.M(4.0f);
        addView(l59Var, euh.c(-1.0f, -1));
        d69Var.setText(M0);
        d69Var.setTextSize(1, 14.0f);
        ane.X(d69Var, yle.Bi, null);
        d69Var.setProgressColor(yle.v0(null, yle.wi, false));
        int i2 = yle.Ql;
        int v0 = yle.v0(null, i2, false);
        yle.v0(null, yle.zi, false);
        d69Var.setBackground(qle.e(v0, 16.0f));
        Drawable background = d69Var.getBackground();
        wme M2 = ane.M(i2);
        d69Var.setBackground(background);
        ane.j(d69Var, background, M2, null, null);
        d69Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(d69Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f));
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setProgressColor(yle.v0(null, yle.wi, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

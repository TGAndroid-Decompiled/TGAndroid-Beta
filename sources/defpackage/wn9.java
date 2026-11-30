package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class wn9 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        TL_iv.RichText richText;
        xn9 xn9Var = (xn9) view;
        mk0 mk0Var = (mk0) tacVar.H;
        vn9 vn9Var = (vn9) tacVar.I;
        mi9 mi9Var = xn9Var.r;
        xn9Var.a = mk0Var;
        xn9Var.s = vn9Var;
        xn9Var.f(gl.M(16.0f), gl.M(1.0f), gl.M(16.0f), gl.M(8.0f));
        xn9Var.c(mk0Var);
        if (vn9Var != null) {
            richText = (TL_iv.RichText) ((ek9) vn9Var).a.u3.get(Long.valueOf(mk0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(mi9Var.getText()).equals(uo9.l(richText))) {
            mi9Var.setTextSilently(yv3.m(uo9.r(richText, null, true), mi9Var.getPaint().getFontMetricsInt(), false, null, 0));
            mi9Var.f();
        }
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new xn9(context, kqbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class xq9 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        TL_iv.RichText richText;
        yq9 yq9Var = (yq9) view;
        jl0 jl0Var = (jl0) becVar.H;
        wq9 wq9Var = (wq9) becVar.I;
        ml9 ml9Var = yq9Var.r;
        yq9Var.a = jl0Var;
        yq9Var.s = wq9Var;
        yq9Var.f(ol.M(16.0f), ol.M(1.0f), ol.M(16.0f), ol.M(8.0f));
        yq9Var.c(jl0Var);
        if (wq9Var != null) {
            richText = (TL_iv.RichText) ((en9) wq9Var).a.u3.get(Long.valueOf(jl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(ml9Var.getText()).equals(vr9.l(richText))) {
            ml9Var.setTextSilently(sx3.m(vr9.r(richText, null, true), ml9Var.getPaint().getFontMetricsInt(), false, null, 0));
            ml9Var.f();
        }
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new yq9(context, rtbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

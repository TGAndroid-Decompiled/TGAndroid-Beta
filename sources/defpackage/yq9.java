package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class yq9 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        TL_iv.RichText richText;
        zq9 zq9Var = (zq9) view;
        jl0 jl0Var = (jl0) cecVar.H;
        xq9 xq9Var = (xq9) cecVar.I;
        nl9 nl9Var = zq9Var.r;
        zq9Var.a = jl0Var;
        zq9Var.s = xq9Var;
        zq9Var.f(ol.M(16.0f), ol.M(1.0f), ol.M(16.0f), ol.M(8.0f));
        zq9Var.c(jl0Var);
        if (xq9Var != null) {
            richText = (TL_iv.RichText) ((fn9) xq9Var).a.u3.get(Long.valueOf(jl0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(nl9Var.getText()).equals(wr9.l(richText))) {
            nl9Var.setTextSilently(sx3.m(wr9.r(richText, null, true), nl9Var.getPaint().getFontMetricsInt(), false, null, 0));
            nl9Var.f();
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new zq9(context, stbVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
public final class z1a extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        TL_iv.RichText richText;
        a2a a2aVar = (a2a) view;
        mn0 mn0Var = (mn0) yrcVar.H;
        y1a y1aVar = (y1a) yrcVar.I;
        pw9 pw9Var = a2aVar.r;
        a2aVar.a = mn0Var;
        a2aVar.s = y1aVar;
        a2aVar.f(cn.M(16.0f), cn.M(1.0f), cn.M(16.0f), cn.M(8.0f));
        a2aVar.c(mn0Var);
        if (y1aVar != null) {
            richText = (TL_iv.RichText) ((gy9) y1aVar).a.x3.get(Long.valueOf(mn0Var.t));
        } else {
            richText = null;
        }
        if (!String.valueOf(pw9Var.getText()).equals(x2a.l(richText))) {
            pw9Var.setTextSilently(s24.m(x2a.r(richText, null, true), pw9Var.getPaint().getFontMetricsInt(), false, null, 0));
            pw9Var.f();
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new a2a(context, z6cVar);
    }

    @Override
    public final boolean f() {
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class w35 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        int i;
        hba hbaVar = (hba) view;
        vo2 vo2Var = d3fVar.l;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        hbaVar.x.setVisibility(8);
        hbaVar.L = null;
        hbaVar.M = null;
        cg0 cg0Var = hbaVar.c;
        cg0Var.setRoundRadius(nm.M(20.0f));
        cg0Var.setImageDrawable(vo2Var);
        eh0 eh0Var = hbaVar.d;
        eh0Var.k(charSequence);
        boolean[] zArr = hbaVar.s;
        zArr[0] = false;
        hbaVar.setSubtitle(charSequence2);
        hua huaVar = hbaVar.e;
        if (zArr[0]) {
            i = aje.h5;
        } else {
            i = aje.l5;
        }
        cke.W(huaVar, i, hbaVar.a);
        ji2 ji2Var = hbaVar.w;
        if (ji2Var != null) {
            ji2Var.setAlpha(1.0f);
        }
        eh0Var.i(null);
        hbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        hba hbaVar = new hba(context, false, false, wieVar, false);
        hbaVar.setCellBackgroundVisible(false);
        return hbaVar;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
public final class y75 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        int i;
        jla jlaVar = (jla) view;
        kr2 kr2Var = lceVar.l;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        jlaVar.x.setVisibility(8);
        jlaVar.L = null;
        jlaVar.M = null;
        vg0 vg0Var = jlaVar.c;
        vg0Var.setRoundRadius(an.M(20.0f));
        vg0Var.setImageDrawable(kr2Var);
        xh0 xh0Var = jlaVar.d;
        xh0Var.k(charSequence);
        boolean[] zArr = jlaVar.s;
        zArr[0] = false;
        jlaVar.setSubtitle(charSequence2);
        i5b i5bVar = jlaVar.e;
        if (zArr[0]) {
            i = ord.h5;
        } else {
            i = ord.l5;
        }
        qsd.W(i5bVar, i, jlaVar.a);
        wk2 wk2Var = jlaVar.w;
        if (wk2Var != null) {
            wk2Var.setAlpha(1.0f);
        }
        xh0Var.i(null);
        jlaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        jla jlaVar = new jla(context, false, false, krdVar, false);
        jlaVar.setCellBackgroundVisible(false);
        return jlaVar;
    }
}

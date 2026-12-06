package defpackage;

import android.content.Context;
import android.view.View;
public final class w05 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        int i;
        haa haaVar = (haa) view;
        uo2 uo2Var = yfcVar.l;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        haaVar.x.setVisibility(8);
        haaVar.I = null;
        haaVar.J = null;
        gf0 gf0Var = haaVar.c;
        gf0Var.setRoundRadius(ul.M(20.0f));
        gf0Var.setImageDrawable(uo2Var);
        ig0 ig0Var = haaVar.d;
        ig0Var.k(charSequence);
        boolean[] zArr = haaVar.s;
        zArr[0] = false;
        haaVar.setSubtitle(charSequence2);
        tta ttaVar = haaVar.e;
        if (zArr[0]) {
            i = svb.n5;
        } else {
            i = svb.r5;
        }
        qwb.W(ttaVar, i, haaVar.a);
        ii2 ii2Var = haaVar.w;
        if (ii2Var != null) {
            ii2Var.setAlpha(1.0f);
        }
        ig0Var.i(null);
        haaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        haa haaVar = new haa(context, false, false, nvbVar, false);
        haaVar.setCellBackgroundVisible(false);
        return haaVar;
    }
}

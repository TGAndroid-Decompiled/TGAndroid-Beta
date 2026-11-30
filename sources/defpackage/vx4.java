package defpackage;

import android.content.Context;
import android.view.View;
public final class vx4 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        int i;
        p5a p5aVar = (p5a) view;
        in2 in2Var = tacVar.l;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        p5aVar.x.setVisibility(8);
        p5aVar.I = null;
        p5aVar.J = null;
        de0 de0Var = p5aVar.c;
        de0Var.setRoundRadius(gl.M(20.0f));
        de0Var.setImageDrawable(in2Var);
        ff0 ff0Var = p5aVar.d;
        ff0Var.k(charSequence);
        boolean[] zArr = p5aVar.s;
        zArr[0] = false;
        p5aVar.setSubtitle(charSequence2);
        qoa qoaVar = p5aVar.e;
        if (zArr[0]) {
            i = pqb.n5;
        } else {
            i = pqb.r5;
        }
        nrb.W(qoaVar, i, p5aVar.a);
        xg2 xg2Var = p5aVar.w;
        if (xg2Var != null) {
            xg2Var.setAlpha(1.0f);
        }
        ff0Var.i(null);
        p5aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        p5a p5aVar = new p5a(context, false, false, kqbVar, false);
        p5aVar.setCellBackgroundVisible(false);
        return p5aVar;
    }
}

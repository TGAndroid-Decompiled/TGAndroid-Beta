package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
public final class y49 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        k0c k0cVar;
        ud6 ud6Var = (ud6) view;
        ud6Var.setGravity(ykcVar.A);
        Object obj = ykcVar.I;
        Typeface typeface = null;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = ykcVar.H;
            if (obj2 instanceof k0c) {
                k0cVar = (k0c) obj2;
            } else {
                k0cVar = null;
            }
            r1c.X(ud6Var, intValue, k0cVar);
        } else {
            q1c q1cVar = r1c.a;
            ud6Var.setTag(2131296711, null);
            ud6Var.setTextColor((int) ykcVar.C);
        }
        ud6Var.setTextSize(1, ykcVar.B);
        if (ykcVar.r) {
            typeface = bm.o();
        }
        ud6Var.setTypeface(typeface);
        int i = ykcVar.i;
        ud6Var.setPadding(i, 0, i, ykcVar.k);
        ud6Var.setText(ykcVar.m);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new h31(context, null, (byte) 7);
    }
}

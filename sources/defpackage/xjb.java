package defpackage;

import android.content.Context;
import android.view.View;
public final class xjb extends xkc {
    public static final int c = 0;
    public gt2 b;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void a(bi9 bi9Var, View view, ykc ykcVar) {
        boolean z;
        nua nuaVar = (nua) view;
        if (ykcVar != null && ykcVar.h) {
            z = true;
        } else {
            z = false;
        }
        nuaVar.l(z, false);
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        nua nuaVar = (nua) view;
        nuaVar.k(ykcVar.w, (fc7) ykcVar.H, false);
        nuaVar.j(ykcVar.e, false);
        nuaVar.l(ykcVar.h, false);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        if (this.b == null) {
            this.b = new gt2(context, k0cVar);
        }
        nua nuaVar = new nua(context, this.b, i);
        nuaVar.x0 = true;
        nuaVar.e0 = true;
        return nuaVar;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.r == ykcVar2.r && ykcVar.e == ykcVar2.e && ykcVar.C == ykcVar2.C) {
            return true;
        }
        return false;
    }
}

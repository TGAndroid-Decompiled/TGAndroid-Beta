package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class yif extends zef {
    static {
        zef.h(new zef());
    }

    public static aff i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        aff M = aff.M(yif.class);
        M.H = tLObject;
        if (tLObject instanceof s8d) {
            j = ((s8d) tLObject).id;
        } else if (tLObject instanceof iqb) {
            j = -((iqb) tLObject).id;
        } else {
            j = 0;
        }
        M.y = j;
        M.m = str;
        if (z) {
            charSequence = rf6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        xif xifVar = (xif) view;
        xifVar.getClass();
        int i = ave.s6;
        wue wueVar = xifVar.f0;
        int u0 = ave.u0(i, wueVar);
        int u02 = ave.u0(ave.Rl, wueVar);
        if (affVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        xifVar.e0 = true;
        xifVar.U = u0;
        xifVar.V = u02;
        if (affVar.H != null) {
            z2 = false;
        }
        xifVar.h0 = z2;
        if (z2 && xifVar.g0 == null) {
            xifVar.g0 = bjf.m(xifVar.getContext(), wueVar);
        }
        xifVar.e(affVar.H, affVar.m, affVar.n, z);
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.y == affVar2.y && affVar.e == affVar2.e && TextUtils.equals(affVar.n, affVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new xif(context, wueVar);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.y == affVar2.y) {
            return true;
        }
        return false;
    }
}

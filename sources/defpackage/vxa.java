package defpackage;

import android.content.Context;
import android.view.View;
public final class vxa extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    public static htc i(r17 r17Var, lyc lycVar) {
        htc M = htc.M(vxa.class);
        M.H = r17Var;
        M.I = lycVar;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        wxa wxaVar = (wxa) view;
        Object obj = htcVar.H;
        if (obj instanceof fi7) {
            wxaVar.f((fi7) obj, z);
        } else if (obj instanceof r17) {
            r17 r17Var = (r17) obj;
            wxaVar.setTag(r17Var);
            wxaVar.f(r17Var.e, z);
        }
        Object obj2 = htcVar.I;
        if (obj2 instanceof lyc) {
            wxaVar.setNeedPlayMessageListener((lyc) obj2);
        }
        wxaVar.e(htcVar.e, false);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d && htcVar.H == htcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        wxa wxaVar = new wxa(0, h8cVar, context);
        wxaVar.setCheckForButtonPress(true);
        return wxaVar;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d && htcVar.H == htcVar2.H) {
            return true;
        }
        return false;
    }
}

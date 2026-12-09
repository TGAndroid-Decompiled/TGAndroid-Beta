package defpackage;

import android.content.Context;
import android.view.View;
public final class xma extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    public static sgc i(yt6 yt6Var, hlc hlcVar) {
        sgc L = sgc.L(xma.class);
        L.H = yt6Var;
        L.I = hlcVar;
        return L;
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yma ymaVar = (yma) view;
        Object obj = sgcVar.H;
        if (obj instanceof pa7) {
            ymaVar.f((pa7) obj, z);
        } else if (obj instanceof yt6) {
            yt6 yt6Var = (yt6) obj;
            ymaVar.setTag(yt6Var);
            ymaVar.f(yt6Var.e, z);
        }
        Object obj2 = sgcVar.I;
        if (obj2 instanceof hlc) {
            ymaVar.setNeedPlayMessageListener((hlc) obj2);
        }
        ymaVar.e(sgcVar.e, false);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yma ymaVar = new yma(0, iwbVar, context);
        ymaVar.setCheckForButtonPress(true);
        return ymaVar;
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H) {
            return true;
        }
        return false;
    }
}

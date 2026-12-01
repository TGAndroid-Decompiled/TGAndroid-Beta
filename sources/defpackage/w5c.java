package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class w5c implements z94, qhc, rhc {
    public final o6c a;

    public w5c(o6c o6cVar) {
        this.a = o6cVar;
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        o6c o6cVar = this.a;
        boolean z = false;
        if (!o6cVar.K.k3 && !o6cVar.y.k3) {
            Object obj = fdcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = o6cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fdc fdcVar = (fdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        o6c o6cVar = this.a;
        if (o6cVar.n) {
            lhc lhcVar = o6cVar.j0;
            if (lhcVar != null) {
                lhcVar.a(Long.valueOf(fdcVar.C), Boolean.FALSE);
            }
        } else if (fdcVar.C == -2) {
            Runnable runnable = o6cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            lhc lhcVar2 = o6cVar.h0;
            if (lhcVar2 != null) {
                lhcVar2.a(Integer.valueOf(fdcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.a.e();
    }

    @Override
    public final void D(float f, int i) {
    }
}

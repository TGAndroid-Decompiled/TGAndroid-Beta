package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class y5c implements y94, thc, uhc {
    public final q6c a;

    public y5c(q6c q6cVar) {
        this.a = q6cVar;
    }

    @Override
    public final Boolean e(hdc hdcVar, View view, Integer num, Float f, Float f2) {
        q6c q6cVar = this.a;
        boolean z = false;
        if (!q6cVar.K.k3 && !q6cVar.y.k3) {
            Object obj = hdcVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = q6cVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        q6c q6cVar = this.a;
        if (q6cVar.n) {
            ohc ohcVar = q6cVar.j0;
            if (ohcVar != null) {
                ohcVar.a(Long.valueOf(hdcVar.C), Boolean.FALSE);
            }
        } else if (hdcVar.C == -2) {
            Runnable runnable = q6cVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            ohc ohcVar2 = q6cVar.h0;
            if (ohcVar2 != null) {
                ohcVar2.a(Integer.valueOf(hdcVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.a.e();
    }

    @Override
    public final void D(float f, int i) {
    }
}

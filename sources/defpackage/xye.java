package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class xye implements lc4, sbf, tbf {
    public final rze a;

    public xye(rze rzeVar) {
        this.a = rzeVar;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.a.e();
    }

    @Override
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        rze rzeVar = this.a;
        boolean z = false;
        if (!rzeVar.N.n3 && !rzeVar.y.n3) {
            Object obj = v6fVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = rzeVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        rze rzeVar = this.a;
        if (rzeVar.n) {
            nbf nbfVar = rzeVar.m0;
            if (nbfVar != null) {
                nbfVar.a(Long.valueOf(v6fVar.C), Boolean.FALSE);
            }
        } else if (v6fVar.C == -2) {
            Runnable runnable = rzeVar.l0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            nbf nbfVar2 = rzeVar.k0;
            if (nbfVar2 != null) {
                nbfVar2.a(Integer.valueOf(v6fVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}

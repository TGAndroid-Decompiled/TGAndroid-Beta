package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
public final class yac implements pb4, vmc, wmc {
    public final rbc a;

    public yac(rbc rbcVar) {
        this.a = rbcVar;
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        rbc rbcVar = this.a;
        boolean z = false;
        if (!rbcVar.K.l3 && !rbcVar.y.l3) {
            Object obj = gicVar.H;
            if (obj instanceof TLRPC.TL_forumTopic) {
                z = rbcVar.l((TLRPC.TL_forumTopic) obj, view, false);
            }
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gic gicVar = (gic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        rbc rbcVar = this.a;
        if (rbcVar.n) {
            qmc qmcVar = rbcVar.j0;
            if (qmcVar != null) {
                qmcVar.a(Long.valueOf(gicVar.C), Boolean.FALSE);
            }
        } else if (gicVar.C == -2) {
            Runnable runnable = rbcVar.i0;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            qmc qmcVar2 = rbcVar.h0;
            if (qmcVar2 != null) {
                qmcVar2.a(Integer.valueOf(gicVar.d), Boolean.FALSE);
            }
        }
    }

    @Override
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        this.a.e();
    }

    @Override
    public final void E(float f, int i) {
    }
}

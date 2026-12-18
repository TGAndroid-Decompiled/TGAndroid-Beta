package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;
public final class e extends AnimatorListenerAdapter {
    public final o a;

    public e(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.a;
        if (oVar.j0.f) {
            oVar.y0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.y0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.l0.i();
            oVar.e1.a(oVar.y0[0].getBackgroundColor(), true);
            oVar.f1.a(oVar.y0[1].getBackgroundColor(), true);
            rx rxVar = oVar.O;
            if (rxVar != null) {
                rxVar.z();
            }
            Object n = nk4.n(1, oVar.h0);
            oVar.T0.Q(oVar.y0[0].b);
            k4c k4cVar = oVar.T0;
            k4cVar.z0 = oVar.y0[0].d;
            k4cVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (n instanceof yw) {
                ((yw) n).a();
            }
            if (n instanceof TLRPC.WebPage) {
                fjd.o((TLRPC.WebPage) n);
            }
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
        articleViewer$WindowView.f = false;
        articleViewer$WindowView.d = false;
        oVar.Y0 = false;
    }
}

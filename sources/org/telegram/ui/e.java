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
            sy syVar = oVar.O;
            if (syVar != null) {
                syVar.z();
            }
            Object n = rl4.n(1, oVar.h0);
            oVar.T0.Q(oVar.y0[0].b);
            m6c m6cVar = oVar.T0;
            m6cVar.z0 = oVar.y0[0].d;
            m6cVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (n instanceof yx) {
                ((yx) n).a();
            }
            if (n instanceof TLRPC.WebPage) {
                sld.o((TLRPC.WebPage) n);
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

package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;
public final class f extends AnimatorListenerAdapter {
    public final o a;

    public f(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.a;
        ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
        sy syVar = oVar.O;
        if (articleViewer$WindowView.e) {
            oVar.y0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.y0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.l0.i();
            oVar.e1.a(oVar.y0[0].getBackgroundColor(), true);
            oVar.f1.a(oVar.y0[1].getBackgroundColor(), true);
            if (syVar != null) {
                syVar.z();
            }
            Object n = pl4.n(1, oVar.h0);
            oVar.T0.Q(oVar.y0[0].b);
            f5c f5cVar = oVar.T0;
            f5cVar.z0 = oVar.y0[0].d;
            f5cVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (n instanceof yx) {
                ((yx) n).a();
            }
            if (n instanceof TLRPC.WebPage) {
                jkd.o((TLRPC.WebPage) n);
            }
        } else if (syVar != null) {
            syVar.release();
            oVar.p();
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = oVar.j0;
        articleViewer$WindowView2.e = false;
        articleViewer$WindowView2.d = false;
        oVar.Y0 = false;
    }
}

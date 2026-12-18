package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.tgnet.TLRPC;
public final class n extends AnimatorListenerAdapter {
    public final boolean a;
    public final ArticleViewer$WindowView b;

    public n(ArticleViewer$WindowView articleViewer$WindowView, boolean z) {
        this.b = articleViewer$WindowView;
        this.a = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ArticleViewer$WindowView articleViewer$WindowView = this.b;
        o oVar = articleViewer$WindowView.L;
        boolean z = articleViewer$WindowView.e;
        boolean z2 = this.a;
        if (z) {
            Object obj = null;
            oVar.y0[0].setBackgroundDrawable(null);
            if (!z2) {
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
                obj = nk4.n(1, oVar.h0);
                oVar.T0.Q(oVar.y0[0].b);
                k4c k4cVar = oVar.T0;
                k4cVar.z0 = oVar.y0[0].d;
                k4cVar.e(true);
                oVar.g0(false);
                oVar.d0();
            }
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (obj instanceof yw) {
                ((yw) obj).a();
            }
            if (obj instanceof TLRPC.WebPage) {
                fjd.o((TLRPC.WebPage) obj);
            }
        } else if (!z2) {
            rx rxVar2 = oVar.O;
            if (rxVar2 != null) {
                rxVar2.release();
                oVar.p();
            } else {
                oVar.S();
                oVar.K();
            }
        }
        articleViewer$WindowView.e = false;
        articleViewer$WindowView.d = false;
        oVar.Y0 = false;
    }
}

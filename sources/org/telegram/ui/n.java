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
                qy qyVar = oVar.O;
                if (qyVar != null) {
                    qyVar.z();
                }
                obj = kl4.n(1, oVar.h0);
                oVar.T0.Q(oVar.y0[0].b);
                qpd qpdVar = oVar.T0;
                qpdVar.z0 = oVar.y0[0].d;
                qpdVar.e(true);
                oVar.g0(false);
                oVar.d0();
            }
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            if (obj instanceof wx) {
                ((wx) obj).a();
            }
            if (obj instanceof TLRPC.WebPage) {
                z4f.o((TLRPC.WebPage) obj);
            }
        } else if (!z2) {
            qy qyVar2 = oVar.O;
            if (qyVar2 != null) {
                qyVar2.release();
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

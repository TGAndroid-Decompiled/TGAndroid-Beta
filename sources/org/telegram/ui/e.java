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
        if (oVar.g0.f) {
            oVar.v0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.v0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.i0.i();
            oVar.b1.a(oVar.v0[0].getBackgroundColor(), true);
            oVar.c1.a(oVar.v0[1].getBackgroundColor(), true);
            ox oxVar = oVar.L;
            if (oxVar != null) {
                oxVar.z();
            }
            Object l = ah4.l(1, oVar.e0);
            oVar.Q0.Q(oVar.v0[0].b);
            lub lubVar = oVar.Q0;
            lubVar.z0 = oVar.v0[0].d;
            lubVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (l instanceof vw) {
                ((vw) l).a();
            }
            if (l instanceof TLRPC.WebPage) {
                p6d.o((TLRPC.WebPage) l);
            }
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
        articleViewer$WindowView.f = false;
        articleViewer$WindowView.d = false;
        oVar.V0 = false;
    }
}

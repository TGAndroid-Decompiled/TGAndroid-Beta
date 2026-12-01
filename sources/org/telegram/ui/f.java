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
        ArticleViewer$WindowView articleViewer$WindowView = oVar.g0;
        rw rwVar = oVar.L;
        if (articleViewer$WindowView.e) {
            oVar.v0[0].setBackgroundDrawable(null);
            m[] mVarArr = oVar.v0;
            m mVar = mVarArr[1];
            mVarArr[1] = mVarArr[0];
            mVarArr[0] = mVar;
            oVar.i0.i();
            oVar.b1.a(oVar.v0[0].getBackgroundColor(), true);
            oVar.c1.a(oVar.v0[1].getBackgroundColor(), true);
            if (rwVar != null) {
                rwVar.z();
            }
            Object m = nf4.m(1, oVar.e0);
            oVar.Q0.Q(oVar.v0[0].b);
            brb brbVar = oVar.Q0;
            brbVar.z0 = oVar.v0[0].d;
            brbVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.v0[1].a();
            oVar.v0[1].setVisibility(8);
            if (m instanceof yv) {
                ((yv) m).a();
            }
            if (m instanceof TLRPC.WebPage) {
                g3d.o((TLRPC.WebPage) m);
            }
        } else if (rwVar != null) {
            rwVar.release();
            oVar.p();
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = oVar.g0;
        articleViewer$WindowView2.e = false;
        articleViewer$WindowView2.d = false;
        oVar.V0 = false;
    }
}

package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c extends AnimatorListenerAdapter {
    public final byte a = 1;
    public final boolean b;
    public final Object c;

    public c(ArticleViewer$WindowView articleViewer$WindowView, boolean z) {
        this.c = articleViewer$WindowView;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = null;
        boolean z = this.b;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                lVar.y0[1].a();
                lVar.y0[1].setVisibility(8);
                lVar.T0.Q(lVar.y0[0].b);
                ate ateVar = lVar.T0;
                k[] kVarArr = lVar.y0;
                ateVar.z0 = kVarArr[0].d;
                kVarArr[z ? 1 : 0].setBackgroundDrawable(null);
                lVar.y0[z ? 1 : 0].setLayerType(0, null);
                lVar.z0 = null;
                lVar.j0.f = false;
                return;
            default:
                ArticleViewer$WindowView articleViewer$WindowView = (ArticleViewer$WindowView) obj;
                l lVar2 = articleViewer$WindowView.L;
                if (articleViewer$WindowView.e) {
                    lVar2.y0[0].setBackgroundDrawable(null);
                    if (!z) {
                        k[] kVarArr2 = lVar2.y0;
                        k kVar = kVarArr2[1];
                        kVarArr2[1] = kVarArr2[0];
                        kVarArr2[0] = kVar;
                        lVar2.l0.i();
                        lVar2.e1.a(lVar2.y0[0].getBackgroundColor(), true);
                        lVar2.f1.a(lVar2.y0[1].getBackgroundColor(), true);
                        wx wxVar = lVar2.O;
                        if (wxVar != null) {
                            wxVar.z();
                        }
                        obj2 = of4.o(1, lVar2.h0);
                        lVar2.T0.Q(lVar2.y0[0].b);
                        ate ateVar2 = lVar2.T0;
                        ateVar2.z0 = lVar2.y0[0].d;
                        ateVar2.e(true);
                        lVar2.g0(false);
                        lVar2.d0();
                    }
                    lVar2.y0[1].a();
                    lVar2.y0[1].setVisibility(8);
                    if (obj2 instanceof ex) {
                        ((ex) obj2).a();
                    }
                    if (obj2 instanceof tcd) {
                        x6g.o((tcd) obj2);
                    }
                } else if (!z) {
                    wx wxVar2 = lVar2.O;
                    if (wxVar2 != null) {
                        wxVar2.release();
                        lVar2.p();
                    } else {
                        lVar2.S();
                        lVar2.K();
                    }
                }
                articleViewer$WindowView.e = false;
                articleViewer$WindowView.d = false;
                lVar2.Y0 = false;
                return;
        }
    }

    public c(l lVar, int i) {
        this.c = lVar;
        this.b = i;
    }
}

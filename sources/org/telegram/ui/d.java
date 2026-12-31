package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d extends AnimatorListenerAdapter {
    public final byte a;
    public final l b;

    public d(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                wx wxVar = lVar.O;
                if (lVar.j0.e) {
                    lVar.y0[0].setBackgroundDrawable(null);
                    k[] kVarArr = lVar.y0;
                    k kVar = kVarArr[1];
                    kVarArr[1] = kVarArr[0];
                    kVarArr[0] = kVar;
                    lVar.l0.i();
                    lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
                    lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
                    if (wxVar != null) {
                        wxVar.z();
                    }
                    Object o = of4.o(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    ate ateVar = lVar.T0;
                    ateVar.z0 = lVar.y0[0].d;
                    ateVar.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (o instanceof ex) {
                        ((ex) o).a();
                    }
                    if (o instanceof tcd) {
                        x6g.o((tcd) o);
                    }
                } else if (wxVar != null) {
                    wxVar.release();
                    lVar.p();
                } else {
                    lVar.S();
                    lVar.K();
                }
                ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
                articleViewer$WindowView.e = false;
                articleViewer$WindowView.d = false;
                lVar.Y0 = false;
                return;
            case 1:
                if (lVar.j0.f) {
                    lVar.y0[0].setBackgroundDrawable(null);
                    k[] kVarArr2 = lVar.y0;
                    k kVar2 = kVarArr2[1];
                    kVarArr2[1] = kVarArr2[0];
                    kVarArr2[0] = kVar2;
                    lVar.l0.i();
                    lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
                    lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
                    wx wxVar2 = lVar.O;
                    if (wxVar2 != null) {
                        wxVar2.z();
                    }
                    Object o2 = of4.o(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    ate ateVar2 = lVar.T0;
                    ateVar2.z0 = lVar.y0[0].d;
                    ateVar2.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (o2 instanceof ex) {
                        ((ex) o2).a();
                    }
                    if (o2 instanceof tcd) {
                        x6g.o((tcd) o2);
                    }
                } else {
                    lVar.S();
                    lVar.K();
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = lVar.j0;
                articleViewer$WindowView2.f = false;
                articleViewer$WindowView2.d = false;
                lVar.Y0 = false;
                return;
            default:
                ArticleViewer$WindowView articleViewer$WindowView3 = lVar.j0;
                wx wxVar3 = lVar.O;
                if (articleViewer$WindowView3.e) {
                    lVar.y0[0].setBackgroundDrawable(null);
                    k[] kVarArr3 = lVar.y0;
                    k kVar3 = kVarArr3[1];
                    kVarArr3[1] = kVarArr3[0];
                    kVarArr3[0] = kVar3;
                    lVar.l0.i();
                    lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
                    lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
                    if (wxVar3 != null) {
                        wxVar3.z();
                    }
                    Object o3 = of4.o(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    ate ateVar3 = lVar.T0;
                    ateVar3.z0 = lVar.y0[0].d;
                    ateVar3.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (o3 instanceof ex) {
                        ((ex) o3).a();
                    }
                    if (o3 instanceof tcd) {
                        x6g.o((tcd) o3);
                    }
                } else if (wxVar3 != null) {
                    wxVar3.release();
                    lVar.p();
                } else {
                    lVar.S();
                    lVar.K();
                }
                ArticleViewer$WindowView articleViewer$WindowView4 = lVar.j0;
                articleViewer$WindowView4.e = false;
                articleViewer$WindowView4.d = false;
                lVar.Y0 = false;
                return;
        }
    }
}

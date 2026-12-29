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
                ay ayVar = lVar.O;
                if (lVar.j0.e) {
                    lVar.y0[0].setBackgroundDrawable(null);
                    k[] kVarArr = lVar.y0;
                    k kVar = kVarArr[1];
                    kVarArr[1] = kVarArr[0];
                    kVarArr[0] = kVar;
                    lVar.l0.i();
                    lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
                    lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
                    if (ayVar != null) {
                        ayVar.z();
                    }
                    Object n = sh4.n(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    yje yjeVar = lVar.T0;
                    yjeVar.z0 = lVar.y0[0].d;
                    yjeVar.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (n instanceof ix) {
                        ((ix) n).a();
                    }
                    if (n instanceof d5d) {
                        fzf.o((d5d) n);
                    }
                } else if (ayVar != null) {
                    ayVar.release();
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
                    ay ayVar2 = lVar.O;
                    if (ayVar2 != null) {
                        ayVar2.z();
                    }
                    Object n2 = sh4.n(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    yje yjeVar2 = lVar.T0;
                    yjeVar2.z0 = lVar.y0[0].d;
                    yjeVar2.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (n2 instanceof ix) {
                        ((ix) n2).a();
                    }
                    if (n2 instanceof d5d) {
                        fzf.o((d5d) n2);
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
                ay ayVar3 = lVar.O;
                if (articleViewer$WindowView3.e) {
                    lVar.y0[0].setBackgroundDrawable(null);
                    k[] kVarArr3 = lVar.y0;
                    k kVar3 = kVarArr3[1];
                    kVarArr3[1] = kVarArr3[0];
                    kVarArr3[0] = kVar3;
                    lVar.l0.i();
                    lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
                    lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
                    if (ayVar3 != null) {
                        ayVar3.z();
                    }
                    Object n3 = sh4.n(1, lVar.h0);
                    lVar.T0.Q(lVar.y0[0].b);
                    yje yjeVar3 = lVar.T0;
                    yjeVar3.z0 = lVar.y0[0].d;
                    yjeVar3.e(true);
                    lVar.g0(false);
                    lVar.d0();
                    lVar.y0[1].a();
                    lVar.y0[1].setVisibility(8);
                    if (n3 instanceof ix) {
                        ((ix) n3).a();
                    }
                    if (n3 instanceof d5d) {
                        fzf.o((d5d) n3);
                    }
                } else if (ayVar3 != null) {
                    ayVar3.release();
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

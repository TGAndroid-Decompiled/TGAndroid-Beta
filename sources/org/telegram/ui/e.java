package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
public final class e extends AnimatorListenerAdapter {
    public final int a;
    public final l b;

    public e(l lVar, int i) {
        this.b = lVar;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        l lVar = this.b;
        ArticleViewer$WindowView articleViewer$WindowView = lVar.j0;
        ArrayList arrayList = lVar.h0;
        if (articleViewer$WindowView.f) {
            ArrayList arrayList2 = new ArrayList();
            lVar.y0[0].setBackgroundDrawable(null);
            k[] kVarArr = lVar.y0;
            k kVar = kVarArr[1];
            kVarArr[1] = kVarArr[0];
            kVarArr[0] = kVar;
            lVar.l0.i();
            lVar.e1.a(lVar.y0[0].getBackgroundColor(), true);
            lVar.f1.a(lVar.y0[1].getBackgroundColor(), true);
            ay ayVar = lVar.O;
            if (ayVar != null) {
                ayVar.z();
            }
            for (int size = arrayList.size() - 1; size > this.a; size--) {
                arrayList2.add(arrayList.remove(size));
            }
            lVar.T0.Q(lVar.y0[0].b);
            yje yjeVar = lVar.T0;
            yjeVar.z0 = lVar.y0[0].d;
            yjeVar.e(true);
            lVar.g0(false);
            lVar.d0();
            lVar.y0[1].a();
            lVar.y0[1].setVisibility(8);
            int size2 = arrayList2.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayList2.get(i);
                i++;
                if (obj instanceof ix) {
                    ((ix) obj).a();
                }
                if (obj instanceof d5d) {
                    fzf.o((d5d) obj);
                }
            }
        } else {
            lVar.S();
            lVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = lVar.j0;
        articleViewer$WindowView2.f = false;
        articleViewer$WindowView2.d = false;
        lVar.Y0 = false;
    }
}

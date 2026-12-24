package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class g extends AnimatorListenerAdapter {
    public final int a;
    public final o b;

    public g(o oVar, int i) {
        this.b = oVar;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.b;
        ArticleViewer$WindowView articleViewer$WindowView = oVar.j0;
        ArrayList arrayList = oVar.h0;
        if (articleViewer$WindowView.f) {
            ArrayList arrayList2 = new ArrayList();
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
            for (int size = arrayList.size() - 1; size > this.a; size--) {
                arrayList2.add(arrayList.remove(size));
            }
            oVar.T0.Q(oVar.y0[0].b);
            m6c m6cVar = oVar.T0;
            m6cVar.z0 = oVar.y0[0].d;
            m6cVar.e(true);
            oVar.g0(false);
            oVar.d0();
            oVar.y0[1].a();
            oVar.y0[1].setVisibility(8);
            int size2 = arrayList2.size();
            int i = 0;
            while (i < size2) {
                Object obj = arrayList2.get(i);
                i++;
                if (obj instanceof yx) {
                    ((yx) obj).a();
                }
                if (obj instanceof TLRPC.WebPage) {
                    sld.o((TLRPC.WebPage) obj);
                }
            }
        } else {
            oVar.S();
            oVar.K();
        }
        ArticleViewer$WindowView articleViewer$WindowView2 = oVar.j0;
        articleViewer$WindowView2.f = false;
        articleViewer$WindowView2.d = false;
        oVar.Y0 = false;
    }
}

package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c extends AnimatorListenerAdapter {
    public final boolean a;
    public final o b;

    public c(o oVar, int i) {
        this.b = oVar;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o oVar = this.b;
        oVar.y0[1].a();
        oVar.y0[1].setVisibility(8);
        oVar.T0.Q(oVar.y0[0].b);
        k4c k4cVar = oVar.T0;
        m[] mVarArr = oVar.y0;
        k4cVar.z0 = mVarArr[0].d;
        boolean z = this.a;
        mVarArr[z ? 1 : 0].setBackgroundDrawable(null);
        oVar.y0[z ? 1 : 0].setLayerType(0, null);
        oVar.z0 = null;
        oVar.j0.f = false;
    }
}

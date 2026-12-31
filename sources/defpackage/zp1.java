package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import java.util.ArrayList;
public final class zp1 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final wf0 c;
    public final vu1 d;
    public final kpa e;
    public final boolean f;
    public final mu1 h;
    public final wu1 n;

    public zp1(wu1 wu1Var, boolean z, boolean z2, wf0 wf0Var, vu1 vu1Var, kpa kpaVar, boolean z3, mu1 mu1Var) {
        this.n = wu1Var;
        this.a = z;
        this.b = z2;
        this.c = wf0Var;
        this.d = vu1Var;
        this.e = kpaVar;
        this.f = z3;
        this.h = mu1Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        wu1 wu1Var = this.n;
        wu1Var.a3[1] = null;
        wu1Var.U2[1].setTranslationY(0.0f);
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        Object[] objArr = this.n.a3;
        if (animator.equals(objArr[1])) {
            wf0 wf0Var = this.c;
            boolean z = this.b;
            boolean z2 = this.a;
            if (!z2 && !z && wf0Var == null) {
                objArr[1] = null;
                return;
            }
            objArr[1] = new AnimatorSet();
            objArr[1].setInterpolator(t43.h);
            objArr[1].setDuration(360L);
            ArrayList arrayList = new ArrayList();
            if (z2) {
                arrayList.add(ObjectAnimator.ofFloat(this.d, View.TRANSLATION_Y, 0.0f));
            }
            if (z) {
                arrayList.add(ObjectAnimator.ofFloat(this.e, View.TRANSLATION_Y, 0.0f));
            }
            if (this.f) {
                arrayList.add(ObjectAnimator.ofFloat(this.h, View.TRANSLATION_Y, 0.0f));
            }
            if (wf0Var != null) {
                arrayList.add(ObjectAnimator.ofFloat(wf0Var, View.TRANSLATION_Y, 0.0f));
            }
            objArr[1].addListener(new hz0(this, (byte) 8));
            objArr[1].playTogether(arrayList);
            objArr[1].start();
        }
    }
}

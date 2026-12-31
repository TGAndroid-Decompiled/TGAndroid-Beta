package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t extends AnimatorListenerAdapter {
    public final u a;

    public t(u uVar) {
        this.a = uVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        u uVar = this.a;
        PhotoViewer photoViewer = uVar.c;
        photoViewer.p4 = (byte) 0;
        photoViewer.H0();
        photoViewer.P0.setAlpha(255);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.F0(uVar.b.intValue());
        }
        ki8 ki8Var = uVar.a;
        if (ki8Var != null) {
            ki8Var.e();
        }
    }
}

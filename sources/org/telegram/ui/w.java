package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class w extends AnimatorListenerAdapter {
    public final x a;

    public w(x xVar) {
        this.a = xVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        x xVar = this.a;
        PhotoViewer photoViewer = xVar.c;
        photoViewer.p4 = (byte) 0;
        photoViewer.H0();
        photoViewer.P0.setAlpha(255);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.G0(xVar.b.intValue());
        }
        ps8 ps8Var = xVar.a;
        if (ps8Var != null) {
            ps8Var.e();
        }
    }
}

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
        photoViewer.I0();
        photoViewer.P0.setAlpha(255);
        photoViewer.i0.invalidate();
        photoViewer.T0.setTranslationY(0.0f);
        if (photoViewer.v4) {
            photoViewer.H0(uVar.b.intValue());
        }
        nl8 nl8Var = uVar.a;
        if (nl8Var != null) {
            nl8Var.e();
        }
    }
}

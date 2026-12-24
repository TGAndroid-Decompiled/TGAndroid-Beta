package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r extends AnimatorListenerAdapter {
    public final byte a;
    public final s b;

    public r(s sVar, int i) {
        this.b = sVar;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        if (this.b.b.u8) {
            PhotoViewer photoViewer = this.b.b;
            if (photoViewer.v1) {
                photoViewer.Q2();
            }
        }
        if (this.a == 3) {
            PhotoViewer photoViewer2 = this.b.b;
            photoViewer2.Q1(false, true, true, photoViewer2.R4);
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        PhotoViewer photoViewer = this.b.b;
        photoViewer.T0.setVisibility(0);
        if (photoViewer.U2()) {
            photoViewer.r0.setVisibility(0);
        } else {
            photoViewer.W0.setVisibility(0);
        }
        photoViewer.J.setVisibility(0);
        if (photoViewer.m2) {
            ut8 ut8Var = photoViewer.U1;
            if (ut8Var.getTag() != null) {
                i = 0;
            } else {
                i = 4;
            }
            ut8Var.setVisibility(i);
        }
        if (!photoViewer.h2 && !photoViewer.i2) {
            int i2 = photoViewer.g2;
            if ((i2 == 0 || i2 == 4 || ((i2 == 2 || i2 == 5) && photoViewer.j7.size() > 1)) && !photoViewer.i4) {
                photoViewer.R0.setVisibility(0);
                photoViewer.S0.setVisibility(0);
                photoViewer.E2();
            }
        }
    }
}

package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
public final class r extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public r(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        float min;
        int i2;
        PhotoViewer photoViewer = this.b;
        photoViewer.s6 = null;
        photoViewer.T0.setVisibility(8);
        photoViewer.W0.setVisibility(8);
        photoViewer.r0.setVisibility(8);
        photoViewer.J.setVisibility(8);
        photoViewer.i1.setVisibility(8);
        photoViewer.j1.setVisibility(8);
        photoViewer.k1.setVisibility(8);
        li8 li8Var = photoViewer.G1;
        if (li8Var != null) {
            li8Var.setVisibility(4);
        }
        photoViewer.s1.setVisibility(8);
        photoViewer.s1.setAlpha(0.0f);
        photoViewer.s1.setTranslationY(-nm.M(10.0f));
        photoViewer.S0.setRotationX(0.0f);
        photoViewer.s1.setEnabled(false);
        photoViewer.O = false;
        if (photoViewer.m2) {
            photoViewer.U1.setVisibility(4);
        }
        int i3 = photoViewer.g2;
        if (i3 == 0 || i3 == 4 || ((i3 == 2 || i3 == 5) && photoViewer.j7.size() > 1)) {
            photoViewer.R0.setVisibility(8);
            photoViewer.S0.setVisibility(8);
            photoViewer.E2();
        }
        Bitmap m = photoViewer.E4.m();
        if (photoViewer.g2 == 11) {
            photoViewer.k6 = photoViewer.a6;
            photoViewer.j6 = photoViewer.Z5;
            photoViewer.l6 = photoViewer.c6;
            photoViewer.m6 = photoViewer.d6;
            photoViewer.h6 = 0.0f;
        }
        if (m != null) {
            float p = photoViewer.E4.p();
            float n = photoViewer.E4.n();
            float min2 = Math.min(photoViewer.j0(2) / p, photoViewer.g0(2, false) / n);
            if (photoViewer.g2 == 1) {
                photoViewer.f6 = -nm.M(36.0f);
                min = photoViewer.k0(false);
            } else {
                int i4 = -nm.M(93.0f);
                if (!photoViewer.s) {
                    i = nm.m / 2;
                } else {
                    i = 0;
                }
                photoViewer.f6 = i4 + i;
                tv6 tv6Var = (tv6) photoViewer.Z4.d;
                if (tv6Var != null && ((i2 = tv6Var.k) == 90 || i2 == 270)) {
                    min = Math.min(photoViewer.j0(photoViewer.w4) / n, photoViewer.h0() / p);
                } else {
                    min = Math.min(photoViewer.j0(photoViewer.w4) / p, photoViewer.h0() / n);
                }
            }
            photoViewer.g6 = min2 / min;
            Rect rect = photoViewer.w2;
            photoViewer.e6 = (rect.left / 2) - (rect.right / 2);
            photoViewer.p6 = System.currentTimeMillis();
            photoViewer.T6 = true;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        photoViewer.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer, fp.g, 0.0f, 1.0f), ObjectAnimator.ofFloat(photoViewer.M1.getToolsView(), View.TRANSLATION_Y, nm.M(186.0f), 0.0f));
        photoViewer.r6.setDuration(200L);
        photoViewer.r6.addListener(new my7(this, (byte) 17));
        photoViewer.r6.start();
    }
}

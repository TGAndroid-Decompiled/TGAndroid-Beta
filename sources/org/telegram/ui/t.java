package org.telegram.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
public final class t extends AnimatorListenerAdapter {
    public final byte a;
    public final PhotoViewer b;

    public t(PhotoViewer photoViewer, int i) {
        this.b = photoViewer;
        this.a = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        boolean z;
        int i;
        PhotoViewer photoViewer = this.b;
        is8 is8Var = photoViewer.Z4;
        xxc xxcVar = null;
        photoViewer.s6 = null;
        photoViewer.T0.setVisibility(8);
        photoViewer.W0.setVisibility(8);
        photoViewer.r0.setVisibility(8);
        photoViewer.i1.setVisibility(8);
        photoViewer.j1.setVisibility(8);
        photoViewer.k1.setVisibility(8);
        photoViewer.s1.setVisibility(8);
        photoViewer.s1.setAlpha(0.0f);
        photoViewer.s1.setTranslationY(-cm.M(10.0f));
        photoViewer.S0.setRotationX(0.0f);
        photoViewer.s1.setEnabled(false);
        photoViewer.O = false;
        if (photoViewer.m2) {
            photoViewer.U1.setVisibility(4);
        }
        int i2 = photoViewer.g2;
        if (i2 == 0 || i2 == 4 || ((i2 == 2 || i2 == 5) && photoViewer.j7.size() > 1)) {
            photoViewer.R0.setVisibility(8);
            photoViewer.S0.setVisibility(8);
            photoViewer.D2();
        }
        if (photoViewer.g2 == 11) {
            photoViewer.k6 = photoViewer.a6;
            photoViewer.j6 = photoViewer.Z5;
            photoViewer.l6 = photoViewer.c6;
            photoViewer.m6 = photoViewer.d6;
            photoViewer.h6 = 0.0f;
        }
        Bitmap m = photoViewer.E4.m();
        if (m != null || photoViewer.v1) {
            tn8 tn8Var = photoViewer.G1;
            int i3 = photoViewer.E4.Y;
            if (photoViewer.g2 != 1) {
                z = true;
            } else {
                z = false;
            }
            s73 s73Var = photoViewer.H1;
            if (photoViewer.v1) {
                xxcVar = (xxc) photoViewer.F2;
            }
            tn8Var.b(m, i3, z, false, s73Var, xxcVar, is8Var.c);
            photoViewer.G1.a();
            int p = photoViewer.E4.p();
            int n = photoViewer.E4.n();
            h07 h07Var = is8Var.c;
            if (h07Var != null) {
                int i4 = h07Var.k;
                if (i4 == 90 || i4 == 270) {
                    n = p;
                    p = n;
                }
                p = (int) (p * h07Var.e);
                n = (int) (n * h07Var.f);
            }
            float f = p;
            float f2 = n;
            float min = Math.min(photoViewer.h0(photoViewer.w4) / f, photoViewer.f0() / f2);
            float min2 = Math.min(photoViewer.h0(1) / f, photoViewer.e0(1, false) / f2);
            if (photoViewer.g2 == 1) {
                float min3 = Math.min(photoViewer.h0(1), photoViewer.e0(1, false));
                min2 = Math.max(min3 / f, min3 / f2);
            }
            photoViewer.g6 = min2 / min;
            Rect rect = photoViewer.w2;
            photoViewer.e6 = (rect.left / 2) - (rect.right / 2);
            int i5 = -cm.M(56.0f);
            if (!photoViewer.s) {
                i = cm.m / 2;
            } else {
                i = 0;
            }
            photoViewer.f6 = i5 + i;
            photoViewer.p6 = System.currentTimeMillis();
            photoViewer.T6 = true;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        photoViewer.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.Y0, View.TRANSLATION_Y, cm.M(48.0f), 0.0f), ObjectAnimator.ofFloat(photoViewer, uo.g, 0.0f, 1.0f), ObjectAnimator.ofFloat(photoViewer.G1, View.ALPHA, 0.0f, 1.0f));
        photoViewer.r6.setDuration(200L);
        photoViewer.r6.addListener(new ra8(this, (byte) 13));
        photoViewer.r6.start();
    }
}

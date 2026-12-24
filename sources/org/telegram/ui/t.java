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
        vt8 vt8Var = photoViewer.Z4;
        j0d j0dVar = null;
        photoViewer.s6 = null;
        photoViewer.T0.setVisibility(8);
        photoViewer.W0.setVisibility(8);
        photoViewer.r0.setVisibility(8);
        photoViewer.i1.setVisibility(8);
        photoViewer.j1.setVisibility(8);
        photoViewer.k1.setVisibility(8);
        photoViewer.s1.setVisibility(8);
        photoViewer.s1.setAlpha(0.0f);
        photoViewer.s1.setTranslationY(-cn.M(10.0f));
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
            photoViewer.E2();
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
            fp8 fp8Var = photoViewer.G1;
            int i3 = photoViewer.E4.Y;
            if (photoViewer.g2 != 1) {
                z = true;
            } else {
                z = false;
            }
            w83 w83Var = photoViewer.H1;
            if (photoViewer.v1) {
                j0dVar = (j0d) photoViewer.F2;
            }
            fp8Var.b(m, i3, z, false, w83Var, j0dVar, vt8Var.c);
            photoViewer.G1.a();
            int p = photoViewer.E4.p();
            int n = photoViewer.E4.n();
            s17 s17Var = vt8Var.c;
            if (s17Var != null) {
                int i4 = s17Var.k;
                if (i4 == 90 || i4 == 270) {
                    n = p;
                    p = n;
                }
                p = (int) (p * s17Var.e);
                n = (int) (n * s17Var.f);
            }
            float f = p;
            float f2 = n;
            float min = Math.min(photoViewer.i0(photoViewer.w4) / f, photoViewer.g0() / f2);
            float min2 = Math.min(photoViewer.i0(1) / f, photoViewer.f0(1, false) / f2);
            if (photoViewer.g2 == 1) {
                float min3 = Math.min(photoViewer.i0(1), photoViewer.f0(1, false));
                min2 = Math.max(min3 / f, min3 / f2);
            }
            photoViewer.g6 = min2 / min;
            Rect rect = photoViewer.w2;
            photoViewer.e6 = (rect.left / 2) - (rect.right / 2);
            int i5 = -cn.M(56.0f);
            if (!photoViewer.s) {
                i = cn.m / 2;
            } else {
                i = 0;
            }
            photoViewer.f6 = i5 + i;
            photoViewer.p6 = System.currentTimeMillis();
            photoViewer.T6 = true;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        photoViewer.r6 = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.Y0, View.TRANSLATION_Y, cn.M(48.0f), 0.0f), ObjectAnimator.ofFloat(photoViewer, up.g, 0.0f, 1.0f), ObjectAnimator.ofFloat(photoViewer.G1, View.ALPHA, 0.0f, 1.0f));
        photoViewer.r6.setDuration(200L);
        photoViewer.r6.addListener(new o58(this, (byte) 15));
        photoViewer.r6.start();
    }
}

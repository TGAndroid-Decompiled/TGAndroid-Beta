package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
public final class x implements ViewTreeObserver.OnPreDrawListener {
    public final cu8 a;
    public final Integer b;
    public final PhotoViewer c;

    public x(PhotoViewer photoViewer, cu8 cu8Var, Integer num) {
        this.c = photoViewer;
        this.a = cu8Var;
        this.b = num;
    }

    @Override
    public final boolean onPreDraw() {
        PhotoViewer photoViewer = this.c;
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        photoViewer.J.setTranslationY(-cn.M(32.0f));
        ViewPropertyAnimator duration = photoViewer.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L);
        m93 m93Var = m93.f;
        duration.setInterpolator(m93Var).start();
        photoViewer.R0.setTranslationY(-cn.M(32.0f));
        photoViewer.R0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
        photoViewer.S0.setTranslationY(-cn.M(32.0f));
        photoViewer.S0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
        photoViewer.T0.setTranslationY(cn.M(32.0f));
        photoViewer.T0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
        photoViewer.W0.setTranslationY(cn.M(32.0f));
        photoViewer.W0.setAlpha(0.0f);
        photoViewer.W0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
        photoViewer.v3.setTranslationY(cn.M(32.0f));
        photoViewer.v3.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(m93Var).start();
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.P0.setAlpha(0);
        photoViewer.p4 = (byte) 4;
        photoViewer.i0.invalidate();
        AnimatorSet animatorSet = new AnimatorSet();
        ir0 ir0Var = photoViewer.T0;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(ir0Var, View.TRANSLATION_Y, ir0Var.getTranslationY(), 0.0f).setDuration(220L);
        duration2.setInterpolator(m93Var);
        ir0 ir0Var2 = photoViewer.T0;
        Property property = View.ALPHA;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(ir0Var2, property, 1.0f).setDuration(220L);
        duration3.setInterpolator(m93Var);
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.i0, property, 0.0f, 1.0f).setDuration(220L), ObjectAnimator.ofFloat(photoViewer.n0, property, 0.0f, 1.0f).setDuration(220L), duration2, duration3);
        animatorSet.addListener(new w(this));
        animatorSet.start();
        return true;
    }
}

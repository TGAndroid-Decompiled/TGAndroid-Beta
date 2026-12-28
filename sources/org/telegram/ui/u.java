package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
public final class u implements ViewTreeObserver.OnPreDrawListener {
    public final nl8 a;
    public final Integer b;
    public final PhotoViewer c;

    public u(PhotoViewer photoViewer, nl8 nl8Var, Integer num) {
        this.c = photoViewer;
        this.a = nl8Var;
        this.b = num;
    }

    @Override
    public final boolean onPreDraw() {
        PhotoViewer photoViewer = this.c;
        photoViewer.k0.getViewTreeObserver().removeOnPreDrawListener(this);
        photoViewer.J.setTranslationY(-nm.M(32.0f));
        ViewPropertyAnimator duration = photoViewer.J.animate().alpha(1.0f).translationY(0.0f).setDuration(150L);
        h63 h63Var = h63.f;
        duration.setInterpolator(h63Var).start();
        photoViewer.R0.setTranslationY(-nm.M(32.0f));
        photoViewer.R0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
        photoViewer.S0.setTranslationY(-nm.M(32.0f));
        photoViewer.S0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
        photoViewer.T0.setTranslationY(nm.M(32.0f));
        photoViewer.T0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
        photoViewer.W0.setTranslationY(nm.M(32.0f));
        photoViewer.W0.setAlpha(0.0f);
        photoViewer.W0.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
        photoViewer.v3.setTranslationY(nm.M(32.0f));
        photoViewer.v3.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setInterpolator(h63Var).start();
        photoViewer.i0.setAlpha(0.0f);
        photoViewer.P0.setAlpha(0);
        photoViewer.p4 = (byte) 4;
        photoViewer.i0.invalidate();
        AnimatorSet animatorSet = new AnimatorSet();
        fq0 fq0Var = photoViewer.T0;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(fq0Var, View.TRANSLATION_Y, fq0Var.getTranslationY(), 0.0f).setDuration(220L);
        duration2.setInterpolator(h63Var);
        fq0 fq0Var2 = photoViewer.T0;
        Property property = View.ALPHA;
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(fq0Var2, property, 1.0f).setDuration(220L);
        duration3.setInterpolator(h63Var);
        animatorSet.playTogether(ObjectAnimator.ofFloat(photoViewer.i0, property, 0.0f, 1.0f).setDuration(220L), ObjectAnimator.ofFloat(photoViewer.n0, property, 0.0f, 1.0f).setDuration(220L), duration2, duration3);
        animatorSet.addListener(new t(this));
        animatorSet.start();
        return true;
    }
}

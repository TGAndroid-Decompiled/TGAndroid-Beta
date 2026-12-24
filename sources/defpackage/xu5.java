package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class xu5 extends FrameLayout {
    public final wu5 a;
    public final mf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public xu5(Activity activity) {
        super(activity);
        wu5 wu5Var = new wu5(bm.M(104.0f), bm.M(111.0f), bm.M(12.0f), 8);
        this.a = wu5Var;
        wu5Var.b(3.0d);
        if (!wu5Var.e) {
            invalidate();
        }
        wu5Var.e = true;
        mf0 mf0Var = new mf0(activity);
        this.b = mf0Var;
        addView(mf0Var, n6f.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(a73.g);
        this.c.setDuration(3000L);
        boolean e = nf6.e(512);
        this.f = e;
        if (e) {
            this.c.start();
        }
        setClipChildren(false);
    }

    public final void a() {
        if (this.d) {
            return;
        }
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.d = true;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.c = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, getScaleX(), 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, getScaleY(), 1.05f, 1.0f));
        this.c.setInterpolator(a73.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            wu5 wu5Var = this.a;
            if (z) {
                wu5Var.b(3.0d);
            }
            if (wu5Var.h != z) {
                wu5Var.h = z;
                ValueAnimator valueAnimator = wu5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    wu5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(wu5Var.i, 0.0f);
                    wu5Var.j = ofFloat;
                    wu5Var.k = (int) (2000.0f / bm.t);
                } else {
                    wu5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(wu5Var.i, 1.0f);
                    wu5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new kd4(wu5Var, (byte) 21));
                ValueAnimator valueAnimator2 = wu5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                wu5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            wu5 wu5Var = this.a;
            wu5Var.c();
            wu5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        wu5 wu5Var = this.a;
        if (i > 0) {
            wu5Var.b(d);
        } else {
            wu5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        wu5 wu5Var = this.a;
        if (wu5Var.e != z) {
            invalidate();
        }
        wu5Var.e = z;
    }
}

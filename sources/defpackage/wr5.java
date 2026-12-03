package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class wr5 extends FrameLayout {
    public final vr5 a;
    public final bf0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public wr5(Activity activity) {
        super(activity);
        vr5 vr5Var = new vr5(pl.M(104.0f), pl.M(111.0f), pl.M(12.0f), 8);
        this.a = vr5Var;
        vr5Var.b(3.0d);
        if (!vr5Var.e) {
            invalidate();
        }
        vr5Var.e = true;
        bf0 bf0Var = new bf0(activity);
        this.b = bf0Var;
        addView(bf0Var, sye.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(k63.g);
        this.c.setDuration(3000L);
        boolean e = hc6.e(512);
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
        this.c.setInterpolator(k63.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            vr5 vr5Var = this.a;
            if (z) {
                vr5Var.b(3.0d);
            }
            if (vr5Var.h != z) {
                vr5Var.h = z;
                ValueAnimator valueAnimator = vr5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    vr5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(vr5Var.i, 0.0f);
                    vr5Var.j = ofFloat;
                    vr5Var.k = (int) (2000.0f / pl.t);
                } else {
                    vr5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(vr5Var.i, 1.0f);
                    vr5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new yh4(vr5Var, (byte) 15));
                ValueAnimator valueAnimator2 = vr5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                vr5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            vr5 vr5Var = this.a;
            vr5Var.c();
            vr5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        vr5 vr5Var = this.a;
        if (i > 0) {
            vr5Var.b(d);
        } else {
            vr5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        vr5 vr5Var = this.a;
        if (vr5Var.e != z) {
            invalidate();
        }
        vr5Var.e = z;
    }
}

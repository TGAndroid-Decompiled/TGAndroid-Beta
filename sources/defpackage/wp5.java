package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
public final class wp5 extends FrameLayout {
    public final vp5 a;
    public final df0 b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public wp5(Activity activity) {
        super(activity);
        vp5 vp5Var = new vp5(hm.L(104.0f), hm.L(111.0f), hm.L(12.0f), 8);
        this.a = vp5Var;
        vp5Var.b(3.0d);
        if (!vp5Var.e) {
            invalidate();
        }
        vp5Var.e = true;
        df0 df0Var = new df0(activity);
        this.b = df0Var;
        addView(df0Var, dve.e(135, 135, 17));
        setWillNotDraw(false);
        AnimatorSet animatorSet = new AnimatorSet();
        this.c = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 1.05f, 1.0f, 1.05f, 1.0f));
        this.c.setInterpolator(r53.g);
        this.c.setDuration(3000L);
        boolean e = ga6.e(512);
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
        this.c.setInterpolator(r53.g);
        this.c.setDuration(400L);
        this.c.start();
    }

    public final void b(boolean z, boolean z2) {
        ValueAnimator ofFloat;
        if (this.e != z) {
            this.e = z;
            vp5 vp5Var = this.a;
            if (z) {
                vp5Var.b(3.0d);
            }
            if (vp5Var.h != z) {
                vp5Var.h = z;
                ValueAnimator valueAnimator = vp5Var.j;
                if (valueAnimator != null) {
                    valueAnimator.removeAllUpdateListeners();
                    vp5Var.j.cancel();
                }
                if (z) {
                    ofFloat = ValueAnimator.ofFloat(vp5Var.i, 0.0f);
                    vp5Var.j = ofFloat;
                    vp5Var.k = (int) (2000.0f / hm.t);
                } else {
                    vp5Var.k = 0;
                    ofFloat = ValueAnimator.ofFloat(vp5Var.i, 1.0f);
                    vp5Var.j = ofFloat;
                }
                ofFloat.addUpdateListener(new ah4(vp5Var, (byte) 13));
                ValueAnimator valueAnimator2 = vp5Var.j;
                if (z2) {
                    valueAnimator2.setDuration(150L);
                } else {
                    valueAnimator2.setDuration(1000L);
                }
                vp5Var.j.start();
                invalidate();
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.f) {
            vp5 vp5Var = this.a;
            vp5Var.c();
            vp5Var.a(canvas, getWidth() / 2, getHeight() / 2, this);
        }
        super.onDraw(canvas);
    }

    public void setAmplitude(double d) {
        if (this.e) {
            return;
        }
        int i = (d > 1.5d ? 1 : (d == 1.5d ? 0 : -1));
        vp5 vp5Var = this.a;
        if (i > 0) {
            vp5Var.b(d);
        } else {
            vp5Var.b(0.0d);
        }
    }

    public void setRoundRadius(int i) {
        this.b.setRoundRadius(i);
    }

    public void setShowWaves(boolean z) {
        vp5 vp5Var = this.a;
        if (vp5Var.e != z) {
            invalidate();
        }
        vp5Var.e = z;
    }
}

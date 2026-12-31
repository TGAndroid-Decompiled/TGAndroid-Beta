package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class yx5 implements Animator.AnimatorListener {
    public final int H;
    public final rc9 I;
    public final cy5 J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final rc9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public yx5(cy5 cy5Var, rc9 rc9Var, int i, float f, float f2, float f3, float f4, int i2, rc9 rc9Var2) {
        this.J = cy5Var;
        this.H = i2;
        this.I = rc9Var2;
        this.f = i;
        this.e = rc9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new vf0(this, (byte) 6));
        ofFloat.setTarget(rc9Var.a);
        ofFloat.addListener(this);
        this.y = 0.0f;
    }

    public final void a(Animator animator) {
        if (!this.x) {
            this.e.q(true);
        }
        this.x = true;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        this.y = 1.0f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        a(animator);
        if (!this.w) {
            int i = this.H;
            rc9 rc9Var = this.I;
            cy5 cy5Var = this.J;
            if (i <= 0) {
                cy5Var.y.a(cy5Var.L, rc9Var);
            } else {
                cy5Var.a.add(rc9Var.a);
                this.n = true;
                if (i > 0) {
                    cy5Var.L.post(new kv4(cy5Var, this, i));
                }
            }
            View view = cy5Var.Q;
            View view2 = rc9Var.a;
            if (view == view2 && view2 == view) {
                cy5Var.Q = null;
            }
        }
    }

    @Override
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override
    public final void onAnimationStart(Animator animator) {
    }
}

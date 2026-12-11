package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
public final class wz5 implements Animator.AnimatorListener {
    public final int E;
    public final zf9 F;
    public final a06 G;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final zf9 e;
    public final byte f;
    public final ValueAnimator h;
    public boolean n;
    public float r;
    public float s;
    public boolean w = false;
    public boolean x = false;
    public float y;

    public wz5(a06 a06Var, zf9 zf9Var, int i, float f, float f2, float f3, float f4, int i2, zf9 zf9Var2) {
        this.G = a06Var;
        this.E = i2;
        this.F = zf9Var2;
        this.f = i;
        this.e = zf9Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = ofFloat;
        ofFloat.addUpdateListener(new kf0(this, (byte) 7));
        ofFloat.setTarget(zf9Var.a);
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
            int i = this.E;
            zf9 zf9Var = this.F;
            a06 a06Var = this.G;
            if (i <= 0) {
                a06Var.y.a(a06Var.I, zf9Var);
            } else {
                a06Var.a.add(zf9Var.a);
                this.n = true;
                if (i > 0) {
                    a06Var.I.post(new gw4(a06Var, this, i));
                }
            }
            View view = a06Var.N;
            View view2 = zf9Var.a;
            if (view == view2 && view2 == view) {
                a06Var.N = null;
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

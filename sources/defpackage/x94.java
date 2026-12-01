package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class x94 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public x94(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        z94 z94Var = (z94) this.d;
        if (z94Var.h) {
            z94Var.d(this.b + this.c, 1.0f);
            if (z94Var.h) {
                z94Var.h = false;
            }
            z94Var.b.D(z94Var.f, z94Var.a);
        }
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                woc wocVar = (woc) this.d;
                wocVar.P = false;
                wocVar.N = true;
                wocVar.a0 = this.b;
                wocVar.b0 = this.c;
                wocVar.requestLayout();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void b(Animator animator) {
    }
}

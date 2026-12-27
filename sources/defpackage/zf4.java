package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zf4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public zf4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        bg4 bg4Var = (bg4) this.d;
        if (bg4Var.h) {
            bg4Var.d(this.b + this.c, 1.0f);
            if (bg4Var.h) {
                bg4Var.h = false;
            }
            bg4Var.b.e0(bg4Var.f, bg4Var.a);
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
                gqe gqeVar = (gqe) this.d;
                gqeVar.S = false;
                gqeVar.Q = true;
                gqeVar.d0 = this.b;
                gqeVar.e0 = this.c;
                gqeVar.requestLayout();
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

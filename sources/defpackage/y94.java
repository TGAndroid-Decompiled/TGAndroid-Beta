package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y94 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public y94(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        aa4 aa4Var = (aa4) this.d;
        if (aa4Var.h) {
            aa4Var.d(this.b + this.c, 1.0f);
            if (aa4Var.h) {
                aa4Var.h = false;
            }
            aa4Var.b.D(aa4Var.f, aa4Var.a);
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
                zoc zocVar = (zoc) this.d;
                zocVar.P = false;
                zocVar.N = true;
                zocVar.a0 = this.b;
                zocVar.b0 = this.c;
                zocVar.requestLayout();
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

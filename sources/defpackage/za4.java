package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class za4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public za4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        bb4 bb4Var = (bb4) this.d;
        if (bb4Var.h) {
            bb4Var.d(this.b + this.c, 1.0f);
            if (bb4Var.h) {
                bb4Var.h = false;
            }
            bb4Var.b.D(bb4Var.f, bb4Var.a);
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
                msc mscVar = (msc) this.d;
                mscVar.P = false;
                mscVar.N = true;
                mscVar.a0 = this.b;
                mscVar.b0 = this.c;
                mscVar.requestLayout();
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

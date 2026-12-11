package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ya4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ya4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    public final void a() {
        ab4 ab4Var = (ab4) this.d;
        if (ab4Var.h) {
            ab4Var.d(this.b + this.c, 1.0f);
            if (ab4Var.h) {
                ab4Var.h = false;
            }
            ab4Var.b.I(ab4Var.f, ab4Var.a);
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
                dsc dscVar = (dsc) this.d;
                dscVar.P = false;
                dscVar.N = true;
                dscVar.a0 = this.b;
                dscVar.b0 = this.c;
                dscVar.requestLayout();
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

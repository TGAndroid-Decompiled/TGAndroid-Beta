package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class wo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public wo4(sib sibVar, float f, int i) {
        this.a = (byte) 1;
        this.d = sibVar;
        this.b = f;
        this.c = i;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        float f2 = this.b;
        int i = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                xo4 xo4Var = (xo4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                xo4Var.b(f, i + 1);
                xo4Var.H = 0.0f;
                xo4Var.invalidate();
                return;
            case 1:
                sib sibVar = (sib) view;
                sibVar.g0 = f2;
                if (sibVar.getValue() != i) {
                    sibVar.e(sibVar.getValue());
                }
                sibVar.invalidate();
                return;
            default:
                ((ujd) view).c(i, f2, false);
                return;
        }
    }

    public wo4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

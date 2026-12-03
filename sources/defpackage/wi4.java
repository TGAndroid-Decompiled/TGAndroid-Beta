package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class wi4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public wi4(s5b s5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = s5bVar;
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
                xi4 xi4Var = (xi4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                xi4Var.b(f, i + 1);
                xi4Var.E = 0.0f;
                xi4Var.invalidate();
                return;
            case 1:
                s5b s5bVar = (s5b) view;
                s5bVar.d0 = f2;
                if (s5bVar.getValue() != i) {
                    s5bVar.e(s5bVar.getValue());
                }
                s5bVar.invalidate();
                return;
            default:
                ((t3d) view).c(i, f2, false);
                return;
        }
    }

    public wi4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class xk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public xk4(g8b g8bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = g8bVar;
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
                yk4 yk4Var = (yk4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                yk4Var.b(f, i + 1);
                yk4Var.H = 0.0f;
                yk4Var.invalidate();
                return;
            case 1:
                g8b g8bVar = (g8b) view;
                g8bVar.g0 = f2;
                if (g8bVar.getValue() != i) {
                    g8bVar.e(g8bVar.getValue());
                }
                g8bVar.invalidate();
                return;
            default:
                ((uuf) view).c(i, f2, false);
                return;
        }
    }

    public xk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

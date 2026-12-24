package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class yo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public yo4(rjb rjbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = rjbVar;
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
                zo4 zo4Var = (zo4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                zo4Var.b(f, i + 1);
                zo4Var.H = 0.0f;
                zo4Var.invalidate();
                return;
            case 1:
                rjb rjbVar = (rjb) view;
                rjbVar.g0 = f2;
                if (rjbVar.getValue() != i) {
                    rjbVar.e(rjbVar.getValue());
                }
                rjbVar.invalidate();
                return;
            default:
                ((eld) view).c(i, f2, false);
                return;
        }
    }

    public yo4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

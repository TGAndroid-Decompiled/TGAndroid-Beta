package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class xi4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public xi4(t5b t5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = t5bVar;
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
                yi4 yi4Var = (yi4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                yi4Var.b(f, i + 1);
                yi4Var.E = 0.0f;
                yi4Var.invalidate();
                return;
            case 1:
                t5b t5bVar = (t5b) view;
                t5bVar.d0 = f2;
                if (t5bVar.getValue() != i) {
                    t5bVar.e(t5bVar.getValue());
                }
                t5bVar.invalidate();
                return;
            default:
                ((u3d) view).c(i, f2, false);
                return;
        }
    }

    public xi4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class zj4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public zj4(tbb tbbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = tbbVar;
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
                ak4 ak4Var = (ak4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ak4Var.b(f, i + 1);
                ak4Var.E = 0.0f;
                ak4Var.invalidate();
                return;
            case 1:
                tbb tbbVar = (tbb) view;
                tbbVar.d0 = f2;
                if (tbbVar.getValue() != i) {
                    tbbVar.e(tbbVar.getValue());
                }
                tbbVar.invalidate();
                return;
            default:
                ((pbd) view).c(i, f2, false);
                return;
        }
    }

    public zj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

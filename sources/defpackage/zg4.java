package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class zg4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public zg4(p2b p2bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = p2bVar;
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
                ah4 ah4Var = (ah4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                ah4Var.b(f, i + 1);
                ah4Var.E = 0.0f;
                ah4Var.invalidate();
                return;
            case 1:
                p2b p2bVar = (p2b) view;
                p2bVar.d0 = f2;
                if (p2bVar.getValue() != i) {
                    p2bVar.e(p2bVar.getValue());
                }
                p2bVar.invalidate();
                return;
            default:
                ((a0d) view).c(i, f2, false);
                return;
        }
    }

    public zg4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

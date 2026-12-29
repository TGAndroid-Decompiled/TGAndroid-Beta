package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
public final class yk4 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final int c;
    public final View d;

    public yk4(z9b z9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = z9bVar;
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
                zk4 zk4Var = (zk4) view;
                if (i == 5) {
                    f = 0.0f;
                } else {
                    f = -f2;
                }
                zk4Var.b(f, i + 1);
                zk4Var.H = 0.0f;
                zk4Var.invalidate();
                return;
            case 1:
                z9b z9bVar = (z9b) view;
                z9bVar.g0 = f2;
                if (z9bVar.getValue() != i) {
                    z9bVar.e(z9bVar.getValue());
                }
                z9bVar.invalidate();
                return;
            default:
                ((ryf) view).c(i, f2, false);
                return;
        }
    }

    public yk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}

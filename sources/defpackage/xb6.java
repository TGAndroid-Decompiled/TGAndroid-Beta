package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class xb6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final yb6 c;

    public xb6(yb6 yb6Var, float f, byte b) {
        this.a = b;
        this.c = yb6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        yb6 yb6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = yb6Var.f;
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.h6, false);
                yb6Var.s = f;
                textView.setTextColor(en2.f(f, v0, v02));
                return;
            default:
                TextView textView2 = yb6Var.d;
                int v03 = ave.v0(null, ave.s6, false);
                int v04 = ave.v0(null, ave.h6, false);
                yb6Var.x = f;
                textView2.setTextColor(en2.f(f, v03, v04));
                return;
        }
    }
}

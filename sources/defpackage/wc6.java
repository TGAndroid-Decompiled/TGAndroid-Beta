package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
public final class wc6 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final xc6 c;

    public wc6(xc6 xc6Var, float f, byte b) {
        this.a = b;
        this.c = xc6Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        xc6 xc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = xc6Var.f;
                int w0 = lvb.w0(null, lvb.y6, false);
                int w02 = lvb.w0(null, lvb.n6, false);
                xc6Var.s = f;
                textView.setTextColor(mo2.f(f, w0, w02));
                return;
            default:
                TextView textView2 = xc6Var.d;
                int w03 = lvb.w0(null, lvb.y6, false);
                int w04 = lvb.w0(null, lvb.n6, false);
                xc6Var.x = f;
                textView2.setTextColor(mo2.f(f, w03, w04));
                return;
        }
    }
}

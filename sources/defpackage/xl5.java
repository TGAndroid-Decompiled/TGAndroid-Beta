package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class xl5 extends AnimatorListenerAdapter {
    public final wl5 a;
    public final ld b;
    public final WindowManager c;
    public final FrameLayout d;
    public final da1 e;
    public final yl5 f;

    public xl5(yl5 yl5Var, wl5 wl5Var, ld ldVar, WindowManager windowManager, FrameLayout frameLayout, da1 da1Var) {
        this.f = yl5Var;
        this.a = wl5Var;
        this.b = ldVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = da1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        v18.f(this.f.h).d(new q65(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}

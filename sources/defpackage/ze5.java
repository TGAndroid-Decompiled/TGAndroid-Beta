package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class ze5 extends AnimatorListenerAdapter {
    public final ye5 a;
    public final ld b;
    public final WindowManager c;
    public final FrameLayout d;
    public final d91 e;
    public final af5 f;

    public ze5(af5 af5Var, ye5 ye5Var, ld ldVar, WindowManager windowManager, FrameLayout frameLayout, d91 d91Var) {
        this.f = af5Var;
        this.a = ye5Var;
        this.b = ldVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = d91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yt7.f(this.f.h).d(new r05(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}

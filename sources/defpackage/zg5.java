package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class zg5 extends AnimatorListenerAdapter {
    public final yg5 a;
    public final kd b;
    public final WindowManager c;
    public final FrameLayout d;
    public final m91 e;
    public final ah5 f;

    public zg5(ah5 ah5Var, yg5 yg5Var, kd kdVar, WindowManager windowManager, FrameLayout frameLayout, m91 m91Var) {
        this.f = ah5Var;
        this.a = yg5Var;
        this.b = kdVar;
        this.c = windowManager;
        this.d = frameLayout;
        this.e = m91Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ov7.f(this.f.h).d(new j25(this.a, this.b, this.c, this.d, this.e, (byte) 7));
    }
}

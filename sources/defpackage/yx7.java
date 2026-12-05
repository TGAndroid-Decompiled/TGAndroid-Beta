package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class yx7 implements OnBackAnimationCallback {
    public final vu4 a;
    public final vu4 b;
    public final tu4 c;
    public final tu4 d;

    public yx7(vu4 vu4Var, vu4 vu4Var2, tu4 tu4Var, tu4 tu4Var2) {
        this.a = vu4Var;
        this.b = vu4Var2;
        this.c = tu4Var;
        this.d = tu4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new fe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new fe0(backEvent));
    }
}

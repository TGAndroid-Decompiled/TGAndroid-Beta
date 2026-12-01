package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class zv7 implements OnBackAnimationCallback {
    public final st4 a;
    public final st4 b;
    public final qt4 c;
    public final qt4 d;

    public zv7(st4 st4Var, st4 st4Var2, qt4 qt4Var, qt4 qt4Var2) {
        this.a = st4Var;
        this.b = st4Var2;
        this.c = qt4Var;
        this.d = qt4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new rd0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new rd0(backEvent));
    }
}

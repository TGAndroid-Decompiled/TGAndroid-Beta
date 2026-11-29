package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class wt7 implements OnBackAnimationCallback {
    public final ws4 a;
    public final ws4 b;
    public final us4 c;
    public final us4 d;

    public wt7(ws4 ws4Var, ws4 ws4Var2, us4 us4Var, us4 us4Var2) {
        this.a = ws4Var;
        this.b = ws4Var2;
        this.c = us4Var;
        this.d = us4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new he0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new he0(backEvent));
    }
}

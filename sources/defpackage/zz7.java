package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class zz7 implements OnBackAnimationCallback {
    public final sv4 a;
    public final sv4 b;
    public final qv4 c;
    public final qv4 d;

    public zz7(sv4 sv4Var, sv4 sv4Var2, qv4 qv4Var, qv4 qv4Var2) {
        this.a = sv4Var;
        this.b = sv4Var2;
        this.c = qv4Var;
        this.d = qv4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new qe0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new qe0(backEvent));
    }
}

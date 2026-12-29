package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class x18 implements OnBackAnimationCallback {
    public final xw4 a;
    public final xw4 b;
    public final vw4 c;
    public final vw4 d;

    public x18(xw4 xw4Var, xw4 xw4Var2, vw4 vw4Var, vw4 vw4Var2) {
        this.a = xw4Var;
        this.b = xw4Var2;
        this.c = vw4Var;
        this.d = vw4Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new gf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new gf0(backEvent));
    }
}

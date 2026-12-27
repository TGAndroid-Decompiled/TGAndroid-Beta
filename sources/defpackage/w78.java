package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
public final class w78 implements OnBackAnimationCallback {
    public final w05 a;
    public final w05 b;
    public final u05 c;
    public final u05 d;

    public w78(w05 w05Var, w05 w05Var2, u05 u05Var, u05 u05Var2) {
        this.a = w05Var;
        this.b = w05Var2;
        this.c = u05Var;
        this.d = u05Var2;
    }

    public final void onBackCancelled() {
        this.d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new zf0(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new zf0(backEvent));
    }
}

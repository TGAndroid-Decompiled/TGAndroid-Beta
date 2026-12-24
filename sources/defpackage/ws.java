package defpackage;

import android.os.Looper;
public final class ws extends mef {
    public static volatile ws b;
    public final pf3 a = new pf3();

    public static ws a() {
        if (b != null) {
            return b;
        }
        synchronized (ws.class) {
            if (b == null) {
                b = new ws();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        pf3 pf3Var = this.a;
        if (pf3Var.c == null) {
            synchronized (pf3Var.a) {
                if (pf3Var.c == null) {
                    pf3Var.c = pf3.a(Looper.getMainLooper());
                }
            }
        }
        pf3Var.c.post(runnable);
    }
}

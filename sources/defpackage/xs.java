package defpackage;

import android.os.Looper;
public final class xs extends e3f {
    public static volatile xs b;
    public final fe3 a = new fe3();

    public static xs a() {
        if (b != null) {
            return b;
        }
        synchronized (xs.class) {
            if (b == null) {
                b = new xs();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        fe3 fe3Var = this.a;
        if (fe3Var.c == null) {
            synchronized (fe3Var.a) {
                if (fe3Var.c == null) {
                    fe3Var.c = fe3.a(Looper.getMainLooper());
                }
            }
        }
        fe3Var.c.post(runnable);
    }
}

package defpackage;

import android.os.Looper;
public final class yt extends enf {
    public static volatile yt b;
    public final ti3 a = new ti3();

    public static yt a() {
        if (b != null) {
            return b;
        }
        synchronized (yt.class) {
            if (b == null) {
                b = new yt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        ti3 ti3Var = this.a;
        if (ti3Var.c == null) {
            synchronized (ti3Var.a) {
                if (ti3Var.c == null) {
                    ti3Var.c = ti3.a(Looper.getMainLooper());
                }
            }
        }
        ti3Var.c.post(runnable);
    }
}

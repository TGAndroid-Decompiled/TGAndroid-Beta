package defpackage;

import android.os.Looper;
public final class yt extends mof {
    public static volatile yt b;
    public final vi3 a = new vi3();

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
        vi3 vi3Var = this.a;
        if (vi3Var.c == null) {
            synchronized (vi3Var.a) {
                if (vi3Var.c == null) {
                    vi3Var.c = vi3.a(Looper.getMainLooper());
                }
            }
        }
        vi3Var.c.post(runnable);
    }
}

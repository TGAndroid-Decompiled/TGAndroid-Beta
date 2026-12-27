package defpackage;

import android.os.Looper;
public final class wt extends r8h {
    public static volatile wt b;
    public final mi3 a = new mi3();

    public static wt a() {
        if (b != null) {
            return b;
        }
        synchronized (wt.class) {
            if (b == null) {
                b = new wt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        mi3 mi3Var = this.a;
        if (mi3Var.c == null) {
            synchronized (mi3Var.a) {
                if (mi3Var.c == null) {
                    mi3Var.c = mi3.a(Looper.getMainLooper());
                }
            }
        }
        mi3Var.c.post(runnable);
    }
}

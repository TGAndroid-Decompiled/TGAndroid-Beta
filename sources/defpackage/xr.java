package defpackage;

import android.os.Looper;
public final class xr extends m4f {
    public static volatile xr b;
    public final jd3 a = new jd3();

    public static xr a() {
        if (b != null) {
            return b;
        }
        synchronized (xr.class) {
            if (b == null) {
                b = new xr();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        jd3 jd3Var = this.a;
        if (jd3Var.c == null) {
            synchronized (jd3Var.a) {
                if (jd3Var.c == null) {
                    jd3Var.c = jd3.a(Looper.getMainLooper());
                }
            }
        }
        jd3Var.c.post(runnable);
    }
}

package defpackage;

import android.os.Looper;
public final class xr extends s2f {
    public static volatile xr b;
    public final gd3 a = new gd3();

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
        gd3 gd3Var = this.a;
        if (gd3Var.c == null) {
            synchronized (gd3Var.a) {
                if (gd3Var.c == null) {
                    gd3Var.c = gd3.a(Looper.getMainLooper());
                }
            }
        }
        gd3Var.c.post(runnable);
    }
}

package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class yk8 {
    public static final yk8 c;
    public final String a;
    public final xk8 b;

    static {
        new yk8("");
        c = new yk8("preload");
    }

    public yk8(String str) {
        xk8 xk8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            xk8Var = new xk8();
        } else {
            xk8Var = null;
        }
        this.b = xk8Var;
    }

    public final synchronized LogSessionId a() {
        xk8 xk8Var;
        xk8Var = this.b;
        xk8Var.getClass();
        return xk8Var.a;
    }
}

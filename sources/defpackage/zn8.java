package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class zn8 {
    public static final zn8 c;
    public final String a;
    public final yn8 b;

    static {
        new zn8("");
        c = new zn8("preload");
    }

    public zn8(String str) {
        yn8 yn8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            yn8Var = new yn8();
        } else {
            yn8Var = null;
        }
        this.b = yn8Var;
    }

    public final synchronized LogSessionId a() {
        yn8 yn8Var;
        yn8Var = this.b;
        yn8Var.getClass();
        return yn8Var.a;
    }
}

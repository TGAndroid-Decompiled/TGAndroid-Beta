package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class wv8 {
    public static final wv8 c;
    public final String a;
    public final vv8 b;

    static {
        new wv8("");
        c = new wv8("preload");
    }

    public wv8(String str) {
        vv8 vv8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            vv8Var = new vv8();
        } else {
            vv8Var = null;
        }
        this.b = vv8Var;
    }

    public final synchronized LogSessionId a() {
        vv8 vv8Var;
        vv8Var = this.b;
        vv8Var.getClass();
        return vv8Var.a;
    }
}

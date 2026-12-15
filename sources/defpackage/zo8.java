package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class zo8 {
    public static final zo8 c;
    public final String a;
    public final yo8 b;

    static {
        new zo8("");
        c = new zo8("preload");
    }

    public zo8(String str) {
        yo8 yo8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            yo8Var = new yo8();
        } else {
            yo8Var = null;
        }
        this.b = yo8Var;
    }

    public final synchronized LogSessionId a() {
        yo8 yo8Var;
        yo8Var = this.b;
        yo8Var.getClass();
        return yo8Var.a;
    }
}

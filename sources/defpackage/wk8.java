package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Build;
public final class wk8 {
    public static final wk8 c;
    public final String a;
    public final vk8 b;

    static {
        new wk8("");
        c = new wk8("preload");
    }

    public wk8(String str) {
        vk8 vk8Var;
        this.a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            vk8Var = new vk8();
        } else {
            vk8Var = null;
        }
        this.b = vk8Var;
    }

    public final synchronized LogSessionId a() {
        vk8 vk8Var;
        vk8Var = this.b;
        vk8Var.getClass();
        return vk8Var.a;
    }
}

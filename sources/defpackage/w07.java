package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class w07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final v17 a;
    public s07 b;

    public w07(Context context, String str, jl8 jl8Var, te9 te9Var, te9 te9Var2, te9 te9Var3, kqf kqfVar, Bundle bundle, Bundle bundle2, vk0 vk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new v17(this, context, str, jl8Var, te9Var, te9Var2, te9Var3, kqfVar, bundle, bundle2, vk0Var);
    }
}

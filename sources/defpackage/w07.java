package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class w07 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final w17 a;
    public s07 b;

    public w07(Context context, String str, jl8 jl8Var, te9 te9Var, te9 te9Var2, te9 te9Var3, jqf jqfVar, Bundle bundle, Bundle bundle2, wk0 wk0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new w17(this, context, str, jl8Var, te9Var, te9Var2, te9Var3, jqfVar, bundle, bundle2, wk0Var);
    }
}

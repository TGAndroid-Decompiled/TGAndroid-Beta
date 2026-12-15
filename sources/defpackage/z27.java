package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
public final class z27 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final a47 a;
    public v27 b;

    public z27(Context context, String str, uo8 uo8Var, fi9 fi9Var, fi9 fi9Var2, fi9 fi9Var3, iuf iufVar, Bundle bundle, Bundle bundle2, il0 il0Var) {
        synchronized (c) {
            HashMap hashMap = d;
            if (!hashMap.containsKey(str)) {
                hashMap.put(str, this);
            } else {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
        }
        this.a = new a47(this, context, str, uo8Var, fi9Var, fi9Var2, fi9Var3, iufVar, bundle, bundle2, il0Var);
    }
}

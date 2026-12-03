package defpackage;

import android.content.Context;
public final class z9d {
    public static final z9d b;
    public v43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static v43 a(Context context) {
        v43 v43Var;
        z9d z9dVar = b;
        synchronized (z9dVar) {
            v43Var = z9dVar.a;
            if (v43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                v43Var = new v43(context, false);
                z9dVar.a = v43Var;
            }
        }
        return v43Var;
    }
}

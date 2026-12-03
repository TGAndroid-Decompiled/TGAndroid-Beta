package defpackage;

import android.content.Context;
public final class z9d {
    public static final z9d b;
    public u43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static u43 a(Context context) {
        u43 u43Var;
        z9d z9dVar = b;
        synchronized (z9dVar) {
            u43Var = z9dVar.a;
            if (u43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                u43Var = new u43(context, false);
                z9dVar.a = u43Var;
            }
        }
        return u43Var;
    }
}

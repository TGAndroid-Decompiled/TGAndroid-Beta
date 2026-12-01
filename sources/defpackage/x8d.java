package defpackage;

import android.content.Context;
public final class x8d {
    public static final x8d b;
    public b43 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static b43 a(Context context) {
        b43 b43Var;
        x8d x8dVar = b;
        synchronized (x8dVar) {
            b43Var = x8dVar.a;
            if (b43Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                b43Var = new b43(context, (byte) 1);
                x8dVar.a = b43Var;
            }
        }
        return b43Var;
    }
}

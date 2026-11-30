package defpackage;

import android.content.Context;
public final class x7d {
    public static final x7d b;
    public vj0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static vj0 a(Context context) {
        vj0 vj0Var;
        x7d x7dVar = b;
        synchronized (x7dVar) {
            vj0Var = x7dVar.a;
            if (vj0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                vj0Var = new vj0(context, 0);
                x7dVar.a = vj0Var;
            }
        }
        return vj0Var;
    }
}

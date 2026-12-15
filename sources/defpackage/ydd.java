package defpackage;

import android.content.Context;
public final class ydd {
    public static final ydd b;
    public q53 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static q53 a(Context context) {
        q53 q53Var;
        ydd yddVar = b;
        synchronized (yddVar) {
            q53Var = yddVar.a;
            if (q53Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                q53Var = new q53(context, (byte) 1);
                yddVar.a = q53Var;
            }
        }
        return q53Var;
    }
}

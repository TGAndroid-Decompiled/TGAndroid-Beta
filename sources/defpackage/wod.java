package defpackage;

import android.content.Context;
public final class wod {
    public static final wod b;
    public zk0 a;

    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static zk0 a(Context context) {
        zk0 zk0Var;
        wod wodVar = b;
        synchronized (wodVar) {
            zk0Var = wodVar.a;
            if (zk0Var == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zk0Var = new zk0(context, false);
                wodVar.a = zk0Var;
            }
        }
        return zk0Var;
    }
}

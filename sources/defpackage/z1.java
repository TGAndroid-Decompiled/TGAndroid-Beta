package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements a15 {
    public final byte a;
    public final Object b;

    public z1(bs5 bs5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((y2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                p63 p63Var = (p63) obj2;
                t53 t53Var = (t53) obj;
                t53Var.getClass();
                Executor executor = p63Var.g;
                if (executor != null) {
                    executor.execute(new l63(p63Var, t53Var, (byte) 0));
                    return etcVar;
                }
                n46.e("executor");
                throw null;
            case 2:
                o73 o73Var = (o73) obj2;
                u45 u45Var = (u45) obj;
                u45Var.getClass();
                o73Var.f().execute(new n73(o73Var, u45Var, (byte) 2));
                return etcVar;
            case 3:
                v73 v73Var = (v73) obj2;
                t53 t53Var2 = (t53) obj;
                t53Var2.getClass();
                Executor executor2 = v73Var.g;
                if (executor2 != null) {
                    executor2.execute(new u73(v73Var, t53Var2, (byte) 2));
                    return etcVar;
                }
                n46.e("executor");
                throw null;
            case 4:
                v23 v23Var = (v23) obj;
                v23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", v23Var);
                return new kra(((lra) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                cx7 cx7Var = (cx7) obj;
                cx7Var.c(bs5.d, str);
                bs5.f(cx7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((ix7) obj2).f(null);
                return etcVar;
            default:
                vw8 vw8Var = (vw8) obj2;
                int intValue = ((Integer) obj).intValue();
                return vw8Var.e[intValue] + ": " + vw8Var.i(intValue).a();
        }
    }

    public z1(ix7 ix7Var, hx7 hx7Var) {
        this.a = (byte) 6;
        this.b = ix7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

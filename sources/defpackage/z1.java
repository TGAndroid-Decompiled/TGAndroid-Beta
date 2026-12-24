package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements c15 {
    public final byte a;
    public final Object b;

    public z1(fs5 fs5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((y2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                r63 r63Var = (r63) obj2;
                v53 v53Var = (v53) obj;
                v53Var.getClass();
                Executor executor = r63Var.g;
                if (executor != null) {
                    executor.execute(new n63(r63Var, v53Var, (byte) 0));
                    return nucVar;
                }
                q46.e("executor");
                throw null;
            case 2:
                q73 q73Var = (q73) obj2;
                w45 w45Var = (w45) obj;
                w45Var.getClass();
                q73Var.f().execute(new p73(q73Var, w45Var, (byte) 2));
                return nucVar;
            case 3:
                x73 x73Var = (x73) obj2;
                v53 v53Var2 = (v53) obj;
                v53Var2.getClass();
                Executor executor2 = x73Var.g;
                if (executor2 != null) {
                    executor2.execute(new w73(x73Var, v53Var2, (byte) 2));
                    return nucVar;
                }
                q46.e("executor");
                throw null;
            case 4:
                x23 x23Var = (x23) obj;
                x23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", x23Var);
                return new ksa(((lsa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                qx7 qx7Var = (qx7) obj;
                qx7Var.c(fs5.d, str);
                fs5.f(qx7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((wx7) obj2).f(null);
                return nucVar;
            default:
                vx8 vx8Var = (vx8) obj2;
                int intValue = ((Integer) obj).intValue();
                return vx8Var.e[intValue] + ": " + vx8Var.i(intValue).a();
        }
    }

    public z1(wx7 wx7Var, vx7 vx7Var) {
        this.a = (byte) 6;
        this.b = wx7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

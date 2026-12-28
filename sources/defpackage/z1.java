package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements ww4 {
    public final byte a;
    public final Object b;

    public z1(hm5 hm5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((y2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                m33 m33Var = (m33) obj2;
                s23 s23Var = (s23) obj;
                s23Var.getClass();
                Executor executor = m33Var.g;
                if (executor != null) {
                    executor.execute(new i33(m33Var, s23Var, (byte) 0));
                    return j4fVar;
                }
                uy5.f("executor");
                throw null;
            case 2:
                k43 k43Var = (k43) obj2;
                q05 q05Var = (q05) obj;
                q05Var.getClass();
                k43Var.f().execute(new j43(k43Var, q05Var, (byte) 2));
                return j4fVar;
            case 3:
                r43 r43Var = (r43) obj2;
                s23 s23Var2 = (s23) obj;
                s23Var2.getClass();
                Executor executor2 = r43Var.g;
                if (executor2 != null) {
                    executor2.execute(new q43(r43Var, s23Var2, (byte) 2));
                    return j4fVar;
                }
                uy5.f("executor");
                throw null;
            case 4:
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", uz2Var);
                return new uha(((vha) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                iq7 iq7Var = (iq7) obj;
                iq7Var.c(hm5.d, str);
                hm5.f(iq7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((oq7) obj2).f(null);
                return j4fVar;
            default:
                gp8 gp8Var = (gp8) obj2;
                int intValue = ((Integer) obj).intValue();
                return gp8Var.e[intValue] + ": " + gp8Var.i(intValue).a();
        }
    }

    public z1(oq7 oq7Var, nq7 nq7Var) {
        this.a = (byte) 6;
        this.b = oq7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

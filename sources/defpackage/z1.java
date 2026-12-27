package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements w05 {
    public final byte a;
    public final Object b;

    public z1(wr5 wr5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        rde rdeVar = rde.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((y2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                j63 j63Var = (j63) obj2;
                n53 n53Var = (n53) obj;
                n53Var.getClass();
                Executor executor = j63Var.g;
                if (executor != null) {
                    executor.execute(new f63(j63Var, n53Var, (byte) 0));
                    return rdeVar;
                }
                i46.f("executor");
                throw null;
            case 2:
                h73 h73Var = (h73) obj2;
                r45 r45Var = (r45) obj;
                r45Var.getClass();
                h73Var.f().execute(new g73(h73Var, r45Var, (byte) 2));
                return rdeVar;
            case 3:
                o73 o73Var = (o73) obj2;
                n53 n53Var2 = (n53) obj;
                n53Var2.getClass();
                Executor executor2 = o73Var.g;
                if (executor2 != null) {
                    executor2.execute(new n73(o73Var, n53Var2, (byte) 2));
                    return rdeVar;
                }
                i46.f("executor");
                throw null;
            case 4:
                p23 p23Var = (p23) obj;
                p23Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", p23Var);
                return new csa(((dsa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                mx7 mx7Var = (mx7) obj;
                mx7Var.c(wr5.d, str);
                wr5.f(mx7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((sx7) obj2).f(null);
                return rdeVar;
            default:
                qx8 qx8Var = (qx8) obj2;
                int intValue = ((Integer) obj).intValue();
                return qx8Var.e[intValue] + ": " + qx8Var.i(intValue).a();
        }
    }

    public z1(sx7 sx7Var, rx7 rx7Var) {
        this.a = (byte) 6;
        this.b = sx7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

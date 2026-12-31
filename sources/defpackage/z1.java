package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements hu4 {
    public final byte a;
    public final Object b;

    public z1(fj5 fj5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((z2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                z13 z13Var = (z13) obj2;
                e13 e13Var = (e13) obj;
                e13Var.getClass();
                Executor executor = z13Var.g;
                if (executor != null) {
                    executor.execute(new v13(z13Var, e13Var, (byte) 0));
                    return fgfVar;
                }
                lv5.f("executor");
                throw null;
            case 2:
                w23 w23Var = (w23) obj2;
                by4 by4Var = (by4) obj;
                by4Var.getClass();
                w23Var.f().execute(new v23(w23Var, by4Var, (byte) 2));
                return fgfVar;
            case 3:
                d33 d33Var = (d33) obj2;
                e13 e13Var2 = (e13) obj;
                e13Var2.getClass();
                Executor executor2 = d33Var.g;
                if (executor2 != null) {
                    executor2.execute(new c33(d33Var, e13Var2, (byte) 2));
                    return fgfVar;
                }
                lv5.f("executor");
                throw null;
            case 4:
                hy2 hy2Var = (hy2) obj;
                hy2Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", hy2Var);
                return new gda(((hda) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                in7 in7Var = (in7) obj;
                in7Var.c(fj5.d, str);
                fj5.f(in7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((on7) obj2).f(null);
                return fgfVar;
            default:
                em8 em8Var = (em8) obj2;
                int intValue = ((Integer) obj).intValue();
                return em8Var.e[intValue] + ": " + em8Var.i(intValue).a();
        }
    }

    public z1(on7 on7Var, nn7 nn7Var) {
        this.a = (byte) 6;
        this.b = on7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

package defpackage;

import android.util.Log;
import java.util.concurrent.Executor;
public final class z1 implements xz4 {
    public final byte a;
    public final Object b;

    public z1(yq5 yq5Var, String str) {
        this.a = (byte) 5;
        this.b = str;
    }

    @Override
    public final Object invoke(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (obj == ((y2) obj2)) {
                    return "(this Collection)";
                }
                return String.valueOf(obj);
            case 1:
                o53 o53Var = (o53) obj2;
                t43 t43Var = (t43) obj;
                t43Var.getClass();
                Executor executor = o53Var.g;
                if (executor != null) {
                    executor.execute(new k53(o53Var, t43Var, (byte) 0));
                    return fscVar;
                }
                j36.e("executor");
                throw null;
            case 2:
                m63 m63Var = (m63) obj2;
                s35 s35Var = (s35) obj;
                s35Var.getClass();
                m63Var.f().execute(new l63(m63Var, s35Var, (byte) 2));
                return fscVar;
            case 3:
                t63 t63Var = (t63) obj2;
                t43 t43Var2 = (t43) obj;
                t43Var2.getClass();
                Executor executor2 = t63Var.g;
                if (executor2 != null) {
                    executor2.execute(new s63(t63Var, t43Var2, (byte) 2));
                    return fscVar;
                }
                j36.e("executor");
                throw null;
            case 4:
                v13 v13Var = (v13) obj;
                v13Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", v13Var);
                return new tqa(((uqa) obj2).a.a(null), null, null);
            case 5:
                String str = (String) obj2;
                fw7 fw7Var = (fw7) obj;
                fw7Var.c(yq5.d, str);
                yq5.f(fw7Var, str);
                return null;
            case 6:
                Throwable th = (Throwable) obj;
                ((lw7) obj2).f(null);
                return fscVar;
            default:
                iw8 iw8Var = (iw8) obj2;
                int intValue = ((Integer) obj).intValue();
                return iw8Var.e[intValue] + ": " + iw8Var.i(intValue).a();
        }
    }

    public z1(lw7 lw7Var, kw7 kw7Var) {
        this.a = (byte) 6;
        this.b = lw7Var;
    }

    public z1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

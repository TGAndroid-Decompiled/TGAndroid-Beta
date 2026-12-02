package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class w03 {
    public static final lhe c = new Object();
    public final yy7 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(yy7 yy7Var) {
        this.a = yy7Var;
        yy7Var.a(new dv2(this, (byte) 3));
    }

    public final lhe a() {
        w03 w03Var = (w03) this.b.get();
        if (w03Var == null) {
            return c;
        }
        return w03Var.a();
    }

    public final boolean b() {
        w03 w03Var = (w03) this.b.get();
        if (w03Var != null && w03Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        w03 w03Var = (w03) this.b.get();
        if (w03Var != null && w03Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, lb0 lb0Var) {
        String i = z00.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new nt0(str, j, lb0Var, (byte) 1));
    }
}

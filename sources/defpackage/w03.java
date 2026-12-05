package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class w03 {
    public static final aje c = new Object();
    public final g08 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(g08 g08Var) {
        this.a = g08Var;
        g08Var.a(new dv2(this, (byte) 3));
    }

    public final aje a() {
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

    public final void d(String str, long j, mb0 mb0Var) {
        String i = a10.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new ot0(str, j, mb0Var, (byte) 1));
    }
}

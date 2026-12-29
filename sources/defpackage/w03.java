package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class w03 {
    public static final ll2 c = new ll2((byte) 17);
    public final m48 a;
    public final AtomicReference b = new AtomicReference(null);

    public w03(m48 m48Var) {
        this.a = m48Var;
        m48Var.a(new ao2(this, (byte) 4));
    }

    public final ll2 a() {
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

    public final void d(String str, long j, qc0 qc0Var) {
        String i = h50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new hu0(str, j, qc0Var, (byte) 1));
    }
}

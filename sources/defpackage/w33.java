package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class w33 {
    public static final h5g c = new h5g((byte) 16);
    public final t98 a;
    public final AtomicReference b = new AtomicReference(null);

    public w33(t98 t98Var) {
        this.a = t98Var;
        t98Var.a(new uq2(this, (byte) 4));
    }

    public final h5g a() {
        w33 w33Var = (w33) this.b.get();
        if (w33Var == null) {
            return c;
        }
        return w33Var.a();
    }

    public final boolean b() {
        w33 w33Var = (w33) this.b.get();
        if (w33Var != null && w33Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        w33 w33Var = (w33) this.b.get();
        if (w33Var != null && w33Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, id0 id0Var) {
        String i = y50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new lv0(str, j, id0Var, (byte) 1));
    }
}

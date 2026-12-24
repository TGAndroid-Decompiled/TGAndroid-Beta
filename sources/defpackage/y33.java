package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
public final class y33 {
    public static final q6g c = new q6g((byte) 16);
    public final qa8 a;
    public final AtomicReference b = new AtomicReference(null);

    public y33(qa8 qa8Var) {
        this.a = qa8Var;
        qa8Var.a(new wq2(this, (byte) 4));
    }

    public final q6g a() {
        y33 y33Var = (y33) this.b.get();
        if (y33Var == null) {
            return c;
        }
        return y33Var.a();
    }

    public final boolean b() {
        y33 y33Var = (y33) this.b.get();
        if (y33Var != null && y33Var.b()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        y33 y33Var = (y33) this.b.get();
        if (y33Var != null && y33Var.c()) {
            return true;
        }
        return false;
    }

    public final void d(String str, long j, id0 id0Var) {
        String i = y50.i("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", i, null);
        }
        this.a.a(new mv0(str, j, id0Var, (byte) 1));
    }
}

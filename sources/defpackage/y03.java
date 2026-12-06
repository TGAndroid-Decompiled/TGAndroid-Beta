package defpackage;

import android.util.Log;
import java.util.concurrent.Callable;
public final class y03 implements Callable {
    public final long a;
    public final z03 b;

    public y03(z03 z03Var, long j) {
        this.b = z03Var;
        this.a = j;
    }

    @Override
    public final Object call() {
        ez6.j(1, "fatal").putLong("timestamp", this.a);
        ((zj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}

package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class yk {
    public final zk a;

    public yk(zk zkVar) {
        this.a = zkVar;
    }

    public final void a(kp2 kp2Var) {
        zk zkVar = this.a;
        synchronized (zkVar) {
            ((ArrayList) zkVar.b).add(kp2Var);
            Object obj = zkVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}

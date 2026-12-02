package defpackage;

import android.util.Log;
import java.util.ArrayList;
public final class zj {
    public final ak a;

    public final void a(dw2 dw2Var) {
        ak akVar = this.a;
        synchronized (akVar) {
            ((ArrayList) akVar.b).add(dw2Var);
            Object obj = akVar.c;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register handler for breadcrumbs events.", null);
            }
        }
    }
}

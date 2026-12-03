package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
public final class zl4 {
    public final bl4 a;
    public final nga b;

    public zl4(bl4 bl4Var, nga ngaVar, jz2 jz2Var, lga lgaVar) {
        bl4Var.getClass();
        ngaVar.getClass();
        jz2Var.getClass();
        lgaVar.getClass();
        this.a = bl4Var;
        this.b = ngaVar;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.8.");
        bl4Var.a();
        Context applicationContext = bl4Var.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(lgaVar);
            j1e.b(hle.a(jz2Var), new yl4(this, lgaVar, null, (byte) 0));
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}

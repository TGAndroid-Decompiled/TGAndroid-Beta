package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
public final class zk2 {
    public static final zo j = new zo("ClearcutLogger.API", new cx5((byte) 10), new Object());
    public final Context a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final uke f;
    public final zd4 g;
    public final rje h;
    public final clf i;

    public zk2(Context context) {
        ?? k55Var = new k55(context, j, (wo) null, new rrf((byte) 13));
        rje rjeVar = rje.a;
        clf clfVar = new clf(context);
        this.e = -1;
        uke ukeVar = uke.DEFAULT;
        this.f = ukeVar;
        this.a = context;
        this.b = context.getPackageName();
        int i = 0;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.", e);
        }
        this.c = i;
        this.e = -1;
        this.d = "VISION";
        this.g = k55Var;
        this.h = rjeVar;
        this.f = ukeVar;
        this.i = clfVar;
    }
}

package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wl {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final ua7 b;
    public final Executor c;
    public final vl d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public wl(Context context, ua7 ua7Var) {
        this.a = context.getApplicationContext();
        this.b = ua7Var;
        Executor a = lg0.a();
        this.c = a;
        this.d = new vl(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new ul(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        vl vlVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(vlVar, intentFilter, 2);
        } else {
            ue.w(context, vlVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl.b():void");
    }
}

package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
public final class wk {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final x97 b;
    public final Executor c;
    public final vk d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public wk(Context context, x97 x97Var) {
        this.a = context.getApplicationContext();
        this.b = x97Var;
        Executor a = lf0.a();
        this.c = a;
        this.d = new vk(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new uk(this, (byte) 1));
    }

    public final void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        vk vkVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(vkVar, intentFilter, 2);
        } else {
            ud.w(context, vkVar, intentFilter, 2);
        }
        b();
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk.b():void");
    }
}

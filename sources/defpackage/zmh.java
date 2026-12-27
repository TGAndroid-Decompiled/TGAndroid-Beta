package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class zmh extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final xk0 c;

    public zmh(xk0 xk0Var, boolean z) {
        this.c = xk0Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        int i;
        if (!this.a) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (true != this.b) {
                    i = 4;
                } else {
                    i = 2;
                }
                context.registerReceiver(this, intentFilter, i);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter) {
        zmh zmhVar;
        int i;
        try {
            try {
                if (this.a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    if (true != this.b) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    zmhVar = this;
                    context.registerReceiver(zmhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    zmhVar = this;
                    context.registerReceiver(zmhVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                zmhVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, yk0 yk0Var, int i, xvg xvgVar, long j, boolean z) {
        j9g b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            xk0 xk0Var = this.c;
            if (byteArray != null) {
                l8b l8bVar = (l8b) xk0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = j9g.a;
                synchronized (j9g.class) {
                    int i3 = j9g.a;
                    dmg dmgVar = dmg.c;
                    b = mbg.b();
                    int i4 = j9g.a;
                }
                l8bVar.K(zsg.n(byteArray2, b), j, z);
                return;
            }
            ((l8b) xk0Var.d).K(xuf.b(23, i, yk0Var, null, xvgVar), j, z);
        } catch (Throwable unused) {
            vsf.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zmh.onReceive(android.content.Context, android.content.Intent):void");
    }
}

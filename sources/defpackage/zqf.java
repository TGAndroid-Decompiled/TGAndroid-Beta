package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
public final class zqf extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final pj0 c;

    public zqf(pj0 pj0Var, boolean z) {
        this.c = pj0Var;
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
        zqf zqfVar;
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
                    zqfVar = this;
                    context.registerReceiver(zqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, i);
                } else {
                    zqfVar = this;
                    context.registerReceiver(zqfVar, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                zqfVar.a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final void c(Bundle bundle, qj0 qj0Var, int i, vze vzeVar, long j, boolean z) {
        gde b;
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            pj0 pj0Var = this.c;
            if (byteArray != null) {
                sgc sgcVar = (sgc) pj0Var.d;
                byte[] byteArray2 = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
                int i2 = gde.a;
                synchronized (gde.class) {
                    int i3 = gde.a;
                    bqe bqeVar = bqe.c;
                    b = jfe.b();
                    int i4 = gde.a;
                }
                sgcVar.D(xwe.n(byteArray2, b), j, z);
                return;
            }
            ((sgc) pj0Var.d).D(syd.b(23, i, qj0Var, null, vzeVar), j, z);
        } catch (Throwable unused) {
            qwd.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    @Override
    public final void onReceive(android.content.Context r19, android.content.Intent r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqf.onReceive(android.content.Context, android.content.Intent):void");
    }
}

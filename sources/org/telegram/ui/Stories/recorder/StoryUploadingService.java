package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements ap7 {
    public rp7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ep7.e().a(this, ep7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ep7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                rp7 rp7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                rp7Var.n = (byte) 100;
                rp7Var.o = round;
                rp7Var.p = z;
                try {
                    new jq7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    yc4.g(th, true);
                }
            }
        } else if (i == ep7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
            stopSelf();
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
        new jq7(a.b).b(33, null);
        ep7.e().n(this, ep7.E5);
        ep7.f(this.d).n(this, ep7.D5);
        if (g11.a) {
            yc4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ep7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", pdc.t0);
        this.d = intExtra;
        if (!pdc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ep7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ep7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (g11.a) {
            yc4.b("start upload story");
        }
        if (this.a == null) {
            dr7.c();
            rp7 rp7Var = new rp7(a.b, null);
            this.a = rp7Var;
            rp7Var.F.icon = 17301640;
            rp7Var.F.when = System.currentTimeMillis();
            rp7 rp7Var2 = this.a;
            rp7Var2.y = dr7.k0;
            rp7Var2.e(sc6.M0(2131689472, null));
            this.a.k(sc6.M0(2131744097, null));
            this.a.d(sc6.M0(2131744097, null));
        }
        this.c = 0.0f;
        rp7 rp7Var3 = this.a;
        rp7Var3.n = (byte) 100;
        rp7Var3.o = 0;
        rp7Var3.p = false;
        try {
            startForeground(33, rp7Var3.b());
        } catch (Throwable th) {
            yc4.g(th, true);
        }
        try {
            new jq7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            yc4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        yc4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements gr7 {
    public xr7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        kr7.e().a(this, kr7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == kr7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                xr7 xr7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                xr7Var.n = (byte) 100;
                xr7Var.o = round;
                xr7Var.p = z;
                try {
                    new ps7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
        } else if (i == kr7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new ps7(a.b).b(33, null);
        kr7.e().n(this, kr7.E5);
        kr7.f(this.d).n(this, kr7.D5);
        if (r11.a) {
            zd4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = kr7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", yfc.t0);
        this.d = intExtra;
        if (!yfc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                kr7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                kr7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (r11.a) {
            zd4.b("start upload story");
        }
        if (this.a == null) {
            lt7.c();
            xr7 xr7Var = new xr7(a.b, null);
            this.a = xr7Var;
            xr7Var.F.icon = 17301640;
            xr7Var.F.when = System.currentTimeMillis();
            xr7 xr7Var2 = this.a;
            xr7Var2.y = lt7.k0;
            xr7Var2.e(ue6.M0(2131689472, null));
            this.a.k(ue6.M0(2131744097, null));
            this.a.d(ue6.M0(2131744097, null));
        }
        this.c = 0.0f;
        xr7 xr7Var3 = this.a;
        xr7Var3.n = (byte) 100;
        xr7Var3.o = 0;
        xr7Var3.p = false;
        try {
            startForeground(33, xr7Var3.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        try {
            new ps7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            zd4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zd4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

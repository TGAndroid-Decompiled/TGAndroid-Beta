package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements kr7 {
    public bs7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        or7.e().a(this, or7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == or7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                bs7 bs7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                bs7Var.n = (byte) 100;
                bs7Var.o = round;
                bs7Var.p = z;
                try {
                    new ts7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
            }
        } else if (i == or7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new ts7(a.b).b(33, null);
        or7.e().n(this, or7.E5);
        or7.f(this.d).n(this, or7.D5);
        if (r11.a) {
            zd4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = or7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", dgc.t0);
        this.d = intExtra;
        if (!dgc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                or7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                or7.f(i5).a(this, i3);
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
            pt7.c();
            bs7 bs7Var = new bs7(a.b, null);
            this.a = bs7Var;
            bs7Var.F.icon = 17301640;
            bs7Var.F.when = System.currentTimeMillis();
            bs7 bs7Var2 = this.a;
            bs7Var2.y = pt7.k0;
            bs7Var2.e(ue6.M0(2131689472, null));
            this.a.k(ue6.M0(2131744092, null));
            this.a.d(ue6.M0(2131744092, null));
        }
        this.c = 0.0f;
        bs7 bs7Var3 = this.a;
        bs7Var3.n = (byte) 100;
        bs7Var3.o = 0;
        bs7Var3.p = false;
        try {
            startForeground(33, bs7Var3.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        try {
            new ts7(a.b).e(null, 33, this.a.b());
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

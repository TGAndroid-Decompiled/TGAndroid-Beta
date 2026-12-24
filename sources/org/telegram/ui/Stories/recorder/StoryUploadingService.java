package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements tw7 {
    public kx7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        xw7.e().a(this, xw7.J5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == xw7.I5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                kx7 kx7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                kx7Var.n = (byte) 100;
                kx7Var.o = round;
                kx7Var.p = z;
                try {
                    new cy7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
        } else if (i == xw7.J5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new cy7(a.b).b(33, null);
        xw7.e().n(this, xw7.J5);
        xw7.f(this.d).n(this, xw7.I5);
        if (l21.a) {
            zf4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = xw7.I5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", znc.t0);
        this.d = intExtra;
        if (!znc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                xw7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                xw7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (l21.a) {
            zf4.b("start upload story");
        }
        if (this.a == null) {
            vy7.c();
            kx7 kx7Var = new kx7(a.b, null);
            this.a = kx7Var;
            kx7Var.F.icon = 17301640;
            kx7Var.F.when = System.currentTimeMillis();
            kx7 kx7Var2 = this.a;
            kx7Var2.y = vy7.k0;
            kx7Var2.e(wi6.M0(2131689472, null));
            this.a.k(wi6.M0(2131743929, null));
            this.a.d(wi6.M0(2131743929, null));
        }
        this.c = 0.0f;
        kx7 kx7Var3 = this.a;
        kx7Var3.n = (byte) 100;
        kx7Var3.o = 0;
        kx7Var3.p = false;
        try {
            startForeground(33, kx7Var3.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        try {
            new cy7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            zf4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zf4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

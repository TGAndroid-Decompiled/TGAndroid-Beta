package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements nu7 {
    public ev7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ru7.e().a(this, ru7.G5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ru7.F5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                ev7 ev7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                ev7Var.n = (byte) 100;
                ev7Var.o = round;
                ev7Var.p = z;
                try {
                    new wv7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
            }
        } else if (i == ru7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new wv7(a.b).b(33, null);
        ru7.e().n(this, ru7.G5);
        ru7.f(this.d).n(this, ru7.F5);
        if (o21.a) {
            lf4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ru7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", djc.t0);
        this.d = intExtra;
        if (!djc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ru7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ru7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            lf4.b("start upload story");
        }
        if (this.a == null) {
            pw7.c();
            ev7 ev7Var = new ev7(a.b, null);
            this.a = ev7Var;
            ev7Var.F.icon = 17301640;
            ev7Var.F.when = System.currentTimeMillis();
            ev7 ev7Var2 = this.a;
            ev7Var2.y = pw7.k0;
            ev7Var2.e(jh6.M0(2131689472, null));
            this.a.k(jh6.M0(2131744024, null));
            this.a.d(jh6.M0(2131744024, null));
        }
        this.c = 0.0f;
        ev7 ev7Var3 = this.a;
        ev7Var3.n = (byte) 100;
        ev7Var3.o = 0;
        ev7Var3.p = false;
        try {
            startForeground(33, ev7Var3.b());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        try {
            new wv7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            lf4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lf4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

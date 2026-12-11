package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements nu7 {
    public ev7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ru7.f(i).a(this, ru7.x1);
            ru7.f(i).a(this, ru7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (ifa.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ru7.x1 || i == ru7.y1) && !a() && !a()) {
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
        } catch (Throwable unused) {
        }
        new wv7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ru7.f(i).n(this, ru7.x1);
            ru7.f(i).n(this, ru7.y1);
        }
        if (o21.a) {
            lf4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (ifa.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            lf4.b("start import service");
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
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (ifa.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            ev7 ev7Var3 = this.a;
            if (z) {
                ev7Var3.k(jh6.M0(2131748997, null));
                this.a.d(jh6.M0(2131748997, null));
            } else {
                ev7Var3.k(jh6.M0(2131748996, null));
                this.a.d(jh6.M0(2131748996, null));
            }
        }
        ev7 ev7Var4 = this.a;
        ev7Var4.n = (byte) 100;
        ev7Var4.o = 0;
        ev7Var4.p = true;
        try {
            startForeground(5, ev7Var4.b());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        new wv7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lf4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

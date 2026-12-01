package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements gr7 {
    public xr7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            kr7.f(i).a(this, kr7.v1);
            kr7.f(i).a(this, kr7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (kca.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == kr7.v1 || i == kr7.w1) && !a() && !a()) {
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
        new ps7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            kr7.f(i).n(this, kr7.v1);
            kr7.f(i).n(this, kr7.w1);
        }
        if (r11.a) {
            zd4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (kca.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (r11.a) {
            zd4.b("start import service");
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
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (kca.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            xr7 xr7Var3 = this.a;
            if (z) {
                xr7Var3.k(ue6.M0(2131749013, null));
                this.a.d(ue6.M0(2131749013, null));
            } else {
                xr7Var3.k(ue6.M0(2131749012, null));
                this.a.d(ue6.M0(2131749012, null));
            }
        }
        xr7 xr7Var4 = this.a;
        xr7Var4.n = (byte) 100;
        xr7Var4.o = 0;
        xr7Var4.p = true;
        try {
            startForeground(5, xr7Var4.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        new ps7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zd4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

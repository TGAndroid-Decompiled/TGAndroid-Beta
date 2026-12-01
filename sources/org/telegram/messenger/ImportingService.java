package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements kr7 {
    public bs7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            or7.f(i).a(this, or7.v1);
            or7.f(i).a(this, or7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (oca.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == or7.v1 || i == or7.w1) && !a() && !a()) {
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
        new ts7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            or7.f(i).n(this, or7.v1);
            or7.f(i).n(this, or7.w1);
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
                if (oca.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (r11.a) {
            zd4.b("start import service");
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
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (oca.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            bs7 bs7Var3 = this.a;
            if (z) {
                bs7Var3.k(ue6.M0(2131749013, null));
                this.a.d(ue6.M0(2131749013, null));
            } else {
                bs7Var3.k(ue6.M0(2131749012, null));
                this.a.d(ue6.M0(2131749012, null));
            }
        }
        bs7 bs7Var4 = this.a;
        bs7Var4.n = (byte) 100;
        bs7Var4.o = 0;
        bs7Var4.p = true;
        try {
            startForeground(5, bs7Var4.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        new ts7(a.b).e(null, 5, this.a.b());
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

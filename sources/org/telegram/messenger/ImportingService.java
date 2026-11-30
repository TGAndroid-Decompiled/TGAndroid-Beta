package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements ap7 {
    public rp7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ep7.f(i).a(this, ep7.v1);
            ep7.f(i).a(this, ep7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (eaa.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ep7.v1 || i == ep7.w1) && !a() && !a()) {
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
        new jq7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ep7.f(i).n(this, ep7.v1);
            ep7.f(i).n(this, ep7.w1);
        }
        if (g11.a) {
            yc4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (eaa.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (g11.a) {
            yc4.b("start import service");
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
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (eaa.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            rp7 rp7Var3 = this.a;
            if (z) {
                rp7Var3.k(sc6.M0(2131749013, null));
                this.a.d(sc6.M0(2131749013, null));
            } else {
                rp7Var3.k(sc6.M0(2131749012, null));
                this.a.d(sc6.M0(2131749012, null));
            }
        }
        rp7 rp7Var4 = this.a;
        rp7Var4.n = (byte) 100;
        rp7Var4.o = 0;
        rp7Var4.p = true;
        try {
            startForeground(5, rp7Var4.b());
        } catch (Throwable th) {
            yc4.g(th, true);
        }
        new jq7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        yc4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

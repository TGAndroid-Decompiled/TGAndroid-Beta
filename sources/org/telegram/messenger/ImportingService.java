package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements hq7 {
    public yq7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            lq7.f(i).a(this, lq7.v1);
            lq7.f(i).a(this, lq7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (kba.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == lq7.v1 || i == lq7.w1) && !a() && !a()) {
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
        new qr7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            lq7.f(i).n(this, lq7.v1);
            lq7.f(i).n(this, lq7.w1);
        }
        if (g11.a) {
            ed4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (kba.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (g11.a) {
            ed4.b("start import service");
        }
        if (this.a == null) {
            ls7.c();
            yq7 yq7Var = new yq7(a.b, null);
            this.a = yq7Var;
            yq7Var.F.icon = 17301640;
            yq7Var.F.when = System.currentTimeMillis();
            yq7 yq7Var2 = this.a;
            yq7Var2.y = ls7.k0;
            yq7Var2.e(xd6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (kba.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            yq7 yq7Var3 = this.a;
            if (z) {
                yq7Var3.k(xd6.M0(2131749013, null));
                this.a.d(xd6.M0(2131749013, null));
            } else {
                yq7Var3.k(xd6.M0(2131749012, null));
                this.a.d(xd6.M0(2131749012, null));
            }
        }
        yq7 yq7Var4 = this.a;
        yq7Var4.n = (byte) 100;
        yq7Var4.o = 0;
        yq7Var4.p = true;
        try {
            startForeground(5, yq7Var4.b());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        new qr7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ed4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

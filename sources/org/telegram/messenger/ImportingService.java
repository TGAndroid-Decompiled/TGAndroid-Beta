package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements ut7 {
    public lu7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            yt7.f(i).a(this, yt7.x1);
            yt7.f(i).a(this, yt7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (vea.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == yt7.x1 || i == yt7.y1) && !a() && !a()) {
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
        new dv7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            yt7.f(i).n(this, yt7.x1);
            yt7.f(i).n(this, yt7.y1);
        }
        if (j21.a) {
            if4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (vea.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (j21.a) {
            if4.b("start import service");
        }
        if (this.a == null) {
            xv7.c();
            lu7 lu7Var = new lu7(a.b, null);
            this.a = lu7Var;
            lu7Var.F.icon = 17301640;
            lu7Var.F.when = System.currentTimeMillis();
            lu7 lu7Var2 = this.a;
            lu7Var2.y = xv7.k0;
            lu7Var2.e(fg6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (vea.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            lu7 lu7Var3 = this.a;
            if (z) {
                lu7Var3.k(fg6.M0(2131749014, null));
                this.a.d(fg6.M0(2131749014, null));
            } else {
                lu7Var3.k(fg6.M0(2131749013, null));
                this.a.d(fg6.M0(2131749013, null));
            }
        }
        lu7 lu7Var4 = this.a;
        lu7Var4.n = (byte) 100;
        lu7Var4.o = 0;
        lu7Var4.p = true;
        try {
            startForeground(5, lu7Var4.b());
        } catch (Throwable th) {
            if4.g(th, true);
        }
        new dv7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        if4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

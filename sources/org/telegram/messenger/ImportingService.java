package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements zr7 {
    public qs7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ds7.f(i).a(this, ds7.v1);
            ds7.f(i).a(this, ds7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (cda.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ds7.v1 || i == ds7.w1) && !a() && !a()) {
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
        new it7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ds7.f(i).n(this, ds7.v1);
            ds7.f(i).n(this, ds7.w1);
        }
        if (d21.a) {
            ue4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (cda.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (d21.a) {
            ue4.b("start import service");
        }
        if (this.a == null) {
            eu7.c();
            qs7 qs7Var = new qs7(a.b, null);
            this.a = qs7Var;
            qs7Var.F.icon = 17301640;
            qs7Var.F.when = System.currentTimeMillis();
            qs7 qs7Var2 = this.a;
            qs7Var2.y = eu7.k0;
            qs7Var2.e(of6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (cda.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            qs7 qs7Var3 = this.a;
            if (z) {
                qs7Var3.k(of6.M0(2131749013, null));
                this.a.d(of6.M0(2131749013, null));
            } else {
                qs7Var3.k(of6.M0(2131749012, null));
                this.a.d(of6.M0(2131749012, null));
            }
        }
        qs7 qs7Var4 = this.a;
        qs7Var4.n = (byte) 100;
        qs7Var4.o = 0;
        qs7Var4.p = true;
        try {
            startForeground(5, qs7Var4.b());
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        new it7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ue4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

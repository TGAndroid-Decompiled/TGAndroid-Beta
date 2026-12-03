package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements as7 {
    public rs7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            es7.f(i).a(this, es7.v1);
            es7.f(i).a(this, es7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (dda.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == es7.v1 || i == es7.w1) && !a() && !a()) {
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
        new jt7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            es7.f(i).n(this, es7.v1);
            es7.f(i).n(this, es7.w1);
        }
        if (e21.a) {
            ve4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (dda.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (e21.a) {
            ve4.b("start import service");
        }
        if (this.a == null) {
            fu7.c();
            rs7 rs7Var = new rs7(a.b, null);
            this.a = rs7Var;
            rs7Var.F.icon = 17301640;
            rs7Var.F.when = System.currentTimeMillis();
            rs7 rs7Var2 = this.a;
            rs7Var2.y = fu7.k0;
            rs7Var2.e(qf6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (dda.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            rs7 rs7Var3 = this.a;
            if (z) {
                rs7Var3.k(qf6.M0(2131749013, null));
                this.a.d(qf6.M0(2131749013, null));
            } else {
                rs7Var3.k(qf6.M0(2131749012, null));
                this.a.d(qf6.M0(2131749012, null));
            }
        }
        rs7 rs7Var4 = this.a;
        rs7Var4.n = (byte) 100;
        rs7Var4.o = 0;
        rs7Var4.p = true;
        try {
            startForeground(5, rs7Var4.b());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        new jt7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ve4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

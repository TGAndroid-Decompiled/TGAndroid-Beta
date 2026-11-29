package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements kp7 {
    public bq7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            op7.f(i).a(this, op7.v1);
            op7.f(i).a(this, op7.w1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (jaa.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == op7.v1 || i == op7.w1) && !a() && !a()) {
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
        new tq7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            op7.f(i).n(this, op7.v1);
            op7.f(i).n(this, op7.w1);
        }
        if (f21.a) {
            fd4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (jaa.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (f21.a) {
            fd4.b("start import service");
        }
        if (this.a == null) {
            nr7.c();
            bq7 bq7Var = new bq7(a.b, null);
            this.a = bq7Var;
            bq7Var.F.icon = 17301640;
            bq7Var.F.when = System.currentTimeMillis();
            bq7 bq7Var2 = this.a;
            bq7Var2.y = nr7.k0;
            bq7Var2.e(nd6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (jaa.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            bq7 bq7Var3 = this.a;
            if (z) {
                bq7Var3.k(nd6.M0(2131748989, null));
                this.a.d(nd6.M0(2131748989, null));
            } else {
                bq7Var3.k(nd6.M0(2131748988, null));
                this.a.d(nd6.M0(2131748988, null));
            }
        }
        bq7 bq7Var4 = this.a;
        bq7Var4.n = (byte) 100;
        bq7Var4.o = 0;
        bq7Var4.p = true;
        try {
            startForeground(5, bq7Var4.b());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        new tq7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        fd4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

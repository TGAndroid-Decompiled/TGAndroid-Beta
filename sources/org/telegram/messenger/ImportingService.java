package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements zu7 {
    public qv7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            dv7.f(i).a(this, dv7.x1);
            dv7.f(i).a(this, dv7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (qfa.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == dv7.x1 || i == dv7.y1) && !a() && !a()) {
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
        new iw7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            dv7.f(i).n(this, dv7.x1);
            dv7.f(i).n(this, dv7.y1);
        }
        if (o21.a) {
            mf4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (qfa.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            mf4.b("start import service");
        }
        if (this.a == null) {
            cx7.c();
            qv7 qv7Var = new qv7(a.b, null);
            this.a = qv7Var;
            qv7Var.F.icon = 17301640;
            qv7Var.F.when = System.currentTimeMillis();
            qv7 qv7Var2 = this.a;
            qv7Var2.y = cx7.k0;
            qv7Var2.e(kh6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (qfa.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            qv7 qv7Var3 = this.a;
            if (z) {
                qv7Var3.k(kh6.M0(2131749005, null));
                this.a.d(kh6.M0(2131749005, null));
            } else {
                qv7Var3.k(kh6.M0(2131749004, null));
                this.a.d(kh6.M0(2131749004, null));
            }
        }
        qv7 qv7Var4 = this.a;
        qv7Var4.n = (byte) 100;
        qv7Var4.o = 0;
        qv7Var4.p = true;
        try {
            startForeground(5, qv7Var4.b());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        new iw7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mf4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}
